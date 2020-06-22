attribute vec3 a_position;
attribute vec3 a_normal;
attribute vec2 a_texCoord0;
attribute vec3 a_tangent;

uniform mat4 u_worldTrans;
uniform mat4 u_projViewTrans;

varying vec4 v_color;
varying vec2 v_texCoord;
varying vec3 v_screenNormal;

void main() {
    v_color = vec4(1, 1, 1, 1);
    v_texCoord = a_texCoord0;

    v_screenNormal = vec4(u_projViewTrans * u_worldTrans * vec4(a_normal, 1.0)).xyz;

    gl_Position = u_projViewTrans * u_worldTrans * vec4(a_position, 1.0);
}