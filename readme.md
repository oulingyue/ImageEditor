# 🖼️ IME Read.ME

#### 👤 Examples image shown is owned by me (Grace Ou), and I authorize the use of this image for this project.

## 📦 Features

- Load and save of`.ppm `, `.png`, `.BMP`,and  `.jpg` images
- Brighten or darken images with given intensity.
- Apply grayscale transformations using value, intensity, Luma, or rgb components.
- Manage multiple images by name
- Option of GUI and Non-GUI (runs entirely through terminal input or script)

---

## 🛠️ Code Structure Overview

### Helper class - pixel

For this assignment, I decided to store information of each pixel as an object defined by the Pixel
class. Within each pixel stores its
x,y coordinate, as well as the rgb values. There are getters to all 5 attributes.

### 4 key interfaces for the Model:

1. **IImageReader Interface**: accounts for reader classes that can take in various types of image
   files. Regardless of file type, we should be able to use an IImageReader to create a IImage model
   using the read function.
    1. the ppmReader class takes in a readable that is in the PPM p3 file format and writes each
       pixel to a new IImage model.

2. **IImage Interface**: represents the image model.
    1. **ImageImpl class**: this class represents the image model.
        * It has an empty constructor that initializes with an empty arraylist.
        * This array list will take in pixels (see helper class - pixel)
        * setPixel will create a new Pixel with given attributes and store it in the array list.
        * getters: retrieves the arraylist, or calculate the current image width and height.

3. **IOperations Interface**: the strategy / different operations we can apply onto the image model.
    * apply method: creates a new image model based on current model values with the given
      operation.
    * both brighten and darken takes in only value between 0 and 255. values is determined/ capped
      using INTEGER.max and INTEGER.min.
    * there's a unique operation class for each of the required operations (8 total).
    * abstractGreyScale class accounts for all the grey scale classes.
    * unique method that determines set rgb values for a specific pixel (unique for each operation
      class)

4. **IImageWriter Interface**: This is the interface for the view of our model.
    * writes an image to an appendable

### Added (Assignment 9):

- new reader and writer for PNG, JPEG, BMP image files.
- constructor for reader and writer with string input for filepath instead of readable.
- **Get Pixel helper:** method that returns a *new* pixel but retains all the original information
  of
  the pixel and the given point.

- **Controller:**
    - **database**: hashmap with image name and the model
    - **operation commands**: takes in destination and source image names. These are correlated to
      the operations.
    - **load/ save commands**: takes in image name and file path.
    - new database is fed into the command's run method instead of specific image.