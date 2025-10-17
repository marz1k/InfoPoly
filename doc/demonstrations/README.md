# pour convertir :
ffmpeg -i video.mp4 -vf "fps=30,scale=1280:-1:flags=lanczos" video.gif
