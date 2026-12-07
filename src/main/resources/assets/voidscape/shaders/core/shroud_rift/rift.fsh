#version 330
#extension GL_ARB_separate_shader_objects : require

#include <minecraft:dynamictransforms.glsl>
#include <minecraft:globals.glsl>
#include <minecraft:oit.glsl>
#include <voidscape:rift.glsl>

layout(location = 0) in vec2 texCoord0;
layout(location = 1) in vec4 vertexColor;

#ifndef OIT_ALPHA_ONLY
layout(location = 0) out vec4 fragColor;
#endif

const vec3 DEEP_COLOR = vec3(0.23, 0.06, 0.23);
const vec3 BODY_COLOR = vec3(0.69, 0.21, 0.62);
const vec3 RIM_COLOR = vec3(0.88, 0.35, 0.82);
const vec3 EDGE_COLOR = vec3(1.0, 0.85, 0.97);
const float BODY_ALPHA = 0.6;

void main() {
    vec4 color = draw(GameTime, texCoord0, vertexColor, DEEP_COLOR, BODY_COLOR, RIM_COLOR, EDGE_COLOR, BODY_ALPHA, ColorModulator);

    #ifdef OIT_ALPHA_ONLY
    executeAlphaOnlyPhase(gl_FragCoord.z, color.a);
    #elif defined(OIT_ACCUMULATE)
    fragColor = sampleColorForAccumulation(color);
    #else
    fragColor = color;
    #endif
}
