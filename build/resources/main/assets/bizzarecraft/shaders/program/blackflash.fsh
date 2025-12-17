#version 150

uniform sampler2D DiffuseSampler;

in vec2 texCoord;

out vec4 fragColor;

void main(){
    vec4 diffuseColor = texture(DiffuseSampler, texCoord);
    float brightness = dot(diffuseColor, vec4(0.299, 0.587, 0.114,0.5));
    float contrast = 6;
    brightness = ((brightness - 0.85) * contrast + 0.85);
    brightness = clamp(brightness, 0.0, 1.0);
    fragColor = vec4(brightness, 0.0, 0.0, 1.0);
}