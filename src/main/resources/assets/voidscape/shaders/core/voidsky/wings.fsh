#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:globals.glsl>
#include <minecraft:matrix.glsl>
#include <minecraft:oit.glsl>

uniform sampler2D Sampler0;
uniform sampler2D Sampler1;

layout(location = 0) in vec4 texProj0;
layout(location = 1) in vec2 texCoord0;
layout(location = 2) in vec4 vertexColor;

const mat4 SCALE_TRANSLATE = mat4(
0.5, 0.0, 0.0, 0.25,
0.0, 0.5, 0.0, 0.25,
0.0, 0.0, 1.0, 0.0,
0.0, 0.0, 0.0, 1.0
);

mat4 end_portal_layer(float layer) {
    mat4 translate = mat4(
    1.0, 0.0, 0.0, 17.0 / layer,
    0.0, 1.0, 0.0, (2.0 + layer / 1.5) * (GameTime * WingSpeed),
    0.0, 0.0, 1.0, 0.0,
    0.0, 0.0, 0.0, 1.0
    );

    mat2 rotate = mat2_rotate_z(radians((layer * layer * 4321.0 + layer * 9.0) * 2.0));

    mat2 scale = mat2((4.5 - layer / 4.0) * 2.0) * WingEffectScale;

    return mat4((scale * 0.8) * rotate) * translate * SCALE_TRANSLATE;
}

#ifndef OIT_ALPHA_ONLY
layout(location = 0) out vec4 fragColor;
#endif

void main() {
    vec3 color = vec3(0);
    float colorMod = 0.15;
    float fade = 0.1;

    float exactTick = 0.5 * 24000.0;
    float dur = 3200.0;
    float phase = cos(radians((mod(exactTick, dur) / dur) * 360.0)) * 0.5 + 0.5;
    float maxPhases = 8.0;
    int phases = int(ceil(phase * maxPhases));
    float lerp = mod(phase, (1.0 / maxPhases)) * maxPhases;
    for (int i = 0; i < phases + 1; ++i) {
        colorMod = 2.0 / (18 - i);
        fade = i == 0 ? 0.1 : i < phases ? 1.0 : lerp;

        color += textureProj(Sampler1, texProj0 * end_portal_layer(float(i + 1))).rgb * vec3(fade);
    }
    float a = texture(Sampler0, texCoord0).a;
    if (a < 0.1) {
        discard;
    }
    vec3 alpha = vec3(a);
    vec4 finalColor = vec4(color * alpha, 1) * vertexColor * ColorModulator;

    #ifdef OIT_ADDITIVE
    finalColor.a = min(0.99, finalColor.a);
    #endif

    #ifdef OIT_ALPHA_ONLY
    executeAlphaOnlyPhase(gl_FragCoord.z, finalColor.a);
    #elif defined(OIT_ACCUMULATE)
    fragColor = sampleColorForAccumulation(vec4(finalColor.rgb, 1.0));
    #else
    fragColor = finalColor;
    #endif
}
