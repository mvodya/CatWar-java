#ifdef GL_ES
precision mediump float;
#endif

uniform mat4 u_worldTrans;
uniform mat4 u_projViewTrans;

varying vec4 v_color;
varying vec2 v_texCoord;
varying vec3 v_screenNormal;

void main() {
    //gl_FragColor = vec4(v_texCoord0, 0.0, 1.0);
    //gl_FragColor = vec4(1, 1, 1, 1);
    //gl_FragColor = vec4(vec3(v_texCoord.s), 1.0);
    //gl_FragColor = vec4(v_screenNormal, 1);
    //float alpha = pow(abs(v_screenNormal.x), 10) * 10;
    float alpha = abs(dot(v_screenNormal, vec4(1, 1, 0, 0)));
    gl_FragColor = vec4(alpha, alpha, alpha, 1);
}