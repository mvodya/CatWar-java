#ifdef GL_ES
precision mediump float;
#endif

varying float v_alpha;

void main() {
    float dt = v_alpha;
    gl_FragColor = vec4(dt, dt, dt, 1);
}