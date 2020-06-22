attribute vec3 a_position;
attribute vec3 a_normal;

uniform mat4 u_worldTrans;
uniform mat4 u_projViewTrans;

varying float v_alpha;

void main() {
    vec3 v_screenNormal = vec4(u_projViewTrans * u_worldTrans * vec4(a_normal, 1.0)).xyz;
    v_alpha = abs(dot(v_screenNormal, vec3(1, 1, 0)));

    gl_Position = u_projViewTrans * u_worldTrans * vec4(a_position, 1.0);
}