/*
  ImageApp: Complete Image Transformations
*/
import java.awt.Color;

public class ImageApp
{
    public static void main(String[] args)
    {
        // use any file from the lib folder
        String pictureFile = "lib/beach.jpg";

        // Original image
        Picture origImg = new Picture(pictureFile);
        Pixel[][] origPixels = origImg.getPixels2D();
        System.out.println("Original top-left pixel color: " + origPixels[0][0].getColor());
        origImg.explore();

        
        // Image #1: Recolor (remove blue, enhance red)
        Picture recoloredImg = new Picture(pictureFile);
        Pixel[][] recoloredPixels = recoloredImg.getPixels2D(); 
        for (Pixel[] row : recoloredPixels) {
            for (Pixel p : row) {
                int red = Math.min(255, p.getRed() + 50); // Use Math.min to ensure red enhancement does not exceed 255
                p.setRed(red);
                p.setBlue(0);
            }
        }
        recoloredImg.explore(); // The explore method allows the pictures to be displayed properly

        
        // Image #2: Photographic negative
        Picture negImg = new Picture(pictureFile);
        Pixel[][] negPixels = negImg.getPixels2D();
        for (Pixel[] row : negPixels) {
            for (Pixel p : row) {
                p.setRed(255 - p.getRed()); // Change each color to its negative by subtracting from 255
                p.setGreen(255 - p.getGreen()); // This allows change is tone of color, light green would turn to purple
                p.setBlue(255 - p.getBlue());
            }
        }
        negImg.explore();

     
        // Image #3: Grayscale
        Picture grayscaleImg = new Picture(pictureFile);
        Pixel[][] grayscalePixels = grayscaleImg.getPixels2D();
        for (Pixel[] row : grayscalePixels) {
            for (Pixel p : row) {
                int avg = (p.getRed() + p.getGreen() + p.getBlue()) / 3;
                p.setRed(avg); // Makes all pictures with same gray tone
                p.setGreen(avg);
                p.setBlue(avg);
            }
        }
        grayscaleImg.explore();

       
        // Image #4: Rotate 180 degrees
        Picture upsidedownImg = new Picture(pictureFile);
        Pixel[][] upsideDownPixels = upsidedownImg.getPixels2D();
        int height = upsideDownPixels.length;
        int width = upsideDownPixels[0].length;
        for (int row = 0; row < height / 2; row++) {
            for (int col = 0; col < width; col++) {
                Pixel top = upsideDownPixels[row][col];
                Pixel bottom = upsideDownPixels[height - 1 - row][width - 1 - col];
                Color temp = top.getColor();
                top.setColor(bottom.getColor());
                bottom.setColor(temp);
            }
        }
        upsidedownImg.explore();

       
        // Image #5: Rotate 90 degrees clockwise
        Picture rotate90Img = new Picture(pictureFile);
        Pixel[][] rotatePixels = rotate90Img.getPixels2D();
        int newHeight = rotatePixels[0].length;
        int newWidth = rotatePixels.length;
        Picture rotated90 = new Picture(newHeight, newWidth);
        Pixel[][] rotated90Pixels = rotated90.getPixels2D();
        for (int row = 0; row < rotatePixels.length; row++) {
            for (int col = 0; col < rotatePixels[0].length; col++) {
                rotated90Pixels[col][newWidth - 1 - row].setColor(rotatePixels[row][col].getColor());
            }
        }
        rotated90.explore();

        // -----------------------------
        // Image #6: Rotate -90 degrees (counterclockwise)
        Picture rotateNeg90Img = new Picture(pictureFile);
        Pixel[][] rotateNegPixels = rotateNeg90Img.getPixels2D();
        int newHeight2 = rotateNegPixels[0].length;
        int newWidth2 = rotateNegPixels.length;
        Picture rotatedNeg90 = new Picture(newHeight2, newWidth2);
        Pixel[][] rotatedNeg90Pixels = rotatedNeg90.getPixels2D();
        for (int row = 0; row < rotateNegPixels.length; row++) {
            for (int col = 0; col < rotateNegPixels[0].length; col++) {
                rotatedNeg90Pixels[newHeight2 - 1 - col][row].setColor(rotateNegPixels[row][col].getColor());
            }
        }
        rotatedNeg90.explore();

        // -----------------------------
        // Final Image: Overlay a small image onto the original
        Picture smallImg = new Picture("lib/door.jpg");
        Pixel[][] smallPixels = smallImg.getPixels2D();
        int startRow = 50;  // row to start overlay
        int startCol = 100; // column to start overlay
        for (int row = 0; row < smallPixels.length; row++) {
            for (int col = 0; col < smallPixels[0].length; col++) {
                if (startRow + row < origPixels.length && startCol + col < origPixels[0].length) {
                    origPixels[startRow + row][startCol + col].setColor(smallPixels[row][col].getColor());
                }
            }
        }
        origImg.explore();
    }
    /*
 
  PSEUDOCODE: Add a smaller image to a larger image


  1. Load the larger image and get its pixel array
     - Picture largeImage = new Picture("large.jpg");
     - Pixel[][] largePixels = largeImage.getPixels2D();

  2. Load the smaller image and get its pixel array
     - Picture smallImage = new Picture("small.jpg");
     - Pixel[][] smallPixels = smallImage.getPixels2D();

  3. Decide where on the large image to place the small image
     - int startRow = row index to start
     - int startCol = column index to start

  4. Loop through all pixels of the small image
     - for each row in smallPixels
         for each column in smallPixels
             - Copy the color from small image pixel to large image pixel
               - largePixels[startRow + row][startCol + col].setColor(smallPixels[row][col].getColor());

  5. Display or save the combined image
     - largeImage.explore()  // or save the image to a file
*/
}