from moviepy.editor import VideoFileClip

# Input and output file paths
input_path = "C:/Users/Vedant/Desktop/IPD VIDEOS LIST/Animals/3. Fish/MVI_2985.MOV"
output_path = "output.mp4"

# Load and convert
clip = VideoFileClip(input_path)
clip.write_videofile(output_path, codec="libx264")
