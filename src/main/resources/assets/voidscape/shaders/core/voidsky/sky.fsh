#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:globals.glsl>
#include <minecraft:matrix.glsl>

uniform sampler2D Sampler1;

layout(location = 0) in vec3 direction;

const mat4 SCALE_TRANSLATE = mat4(
0.5, 0.0, 0.0, 0.25,
0.0, 0.5, 0.0, 0.25,
0.0, 0.0, 1.0, 0.0,
0.0, 0.0, 0.0, 1.0
);

mat4 end_portal_layer(float layer) {
    mat4 translate = mat4(
    1.0, 0.0, 0.0, 17.0 / layer,
    0.0, 1.0, 0.0, (2.0 + layer / 1.5) * (GameTime * 1.5),
    0.0, 0.0, 1.0, 0.0,
    0.0, 0.0, 0.0, 1.0
    );

    mat2 rotate = mat2_rotate_z(radians((layer * layer * 4321.0 + layer * 9.0) * 2.0));

    mat2 scale = mat2(4.5 - layer / 4.0);

    return mat4(scale * rotate) * translate * SCALE_TRANSLATE;
}

layout(location = 0) out vec4 fragColor;

void main() {
    vec3 axis = abs(direction);
    vec4 texProj0;
    if (axis.x >= axis.y && axis.x >= axis.z) {
        texProj0 = vec4(direction.z, direction.y, 0.0, axis.x);
    } else if (axis.y >= axis.z) {
        texProj0 = vec4(direction.x, direction.z, 0.0, axis.y);
    } else {
        texProj0 = vec4(direction.x, direction.y, 0.0, axis.z);
    }

    vec3 color = vec3(0);
    float colorMod = 0.15;
    float fade = 0.1;

    float exactTick = GameTime * 24000.0;
    float dur = 3200.0;
    float phase = cos(radians((mod(exactTick, dur) / dur) * 360.0)) * 0.5 + 0.5;
    float maxPhases = 8.0;
    int phases = int(ceil(phase * maxPhases));
    float lerp = mod(phase, (1.0 / maxPhases)) * maxPhases;
    for (int i = 0; i < phases + 1; ++i) {
        colorMod = 2.0 / (18 - i);
        fade = i == 0 ? 0.1 : i < phases ? 1.0 : lerp;

        float r = (/*RANDOM.nextFloat() * */0.5 + 0.1) * colorMod * fade;
        float g = (/*RANDOM.nextFloat() * */0.5 + 0.4) * colorMod * fade * 0.4;
        float b = (/*RANDOM.nextFloat() * */0.5 + 0.5) * colorMod * fade * 0.8;

        color += textureProj(Sampler1, texProj0 * end_portal_layer(float(i + 1))).rgb * vec3(r, g, b);
    }

    fragColor = vec4(color, 1.0);
}
