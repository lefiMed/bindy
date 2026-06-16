#ifdef GL_ES
#define LOWP lowp
precision mediump float;
#else
#define LOWP
#endif

varying vec2 v_texCoords;
uniform sampler2D u_texture;
uniform float radis;
uniform vec2 center;

const vec4 color = vec4(0.3);

void main() {
   vec4 coords = texture2D(u_texture, v_texCoords);
   vec2 uv = gl_FragCoord.xy;
   
   float x = gl_FragCoord.x;
   float y = gl_FragCoord.y;
   
   //float r = sqrt(pow(x,2.0)+pow(y,2.0));
   float r = distance(gl_FragCoord.xy,center);
   
  //   gl_FragColor = vec4(vec3(cos(radis*0.02-r*0.1)),1.0);   
     
     
   
   
   
    if(r>radis)
	   //if(x<cx && y<cy)
    gl_FragColor = vec4(0.0);
   else
    gl_FragColor = color;

}