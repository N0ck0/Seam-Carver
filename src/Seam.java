import tester.*;
import javalib.impworld.*;
import javalib.worldimages.*;
import java.awt.Color;
import java.util.Iterator;
import java.util.function.Function;
import java.util.ArrayList;

//To represent a Pixel of an image
interface IPixel {
  
  // Returns the corresponding IPixel at this IPixel's 4 main directions 
  // Will always return an EdgePixel when called on an EdgePixel
  IPixel upPixel();
  
  IPixel rightPixel();
  
  IPixel downPixel();
  
  IPixel leftPixel();
  
  // Returns the corresponding IPixel at this IPixel's 4 corners
  // Will always return an EdgePixel when called on an EdgePixel
  IPixel upLeftPixel();
  
  IPixel upRightPixel();
  
  IPixel downLeftPixel();
  
  IPixel downRightPixel();
  
  // Returns the color of this IPixel
  Color color();
  
  // Modifies the color of this IPixel to be the given Color
  void setColor(Color color);
  
  // Returns the brightness of this pixel, defined as the average of the RGB (out of 255)
  // divided by 255 to give a double between 0 and 1
  double brightness();
  
  // Returns the horizontal energy of this pixel, which uses an equation to determine the difference
  // between the left and the right of this pixel
  double horEnergy();
  
  // Returns the vertical energy of this pixel, which uses an equation to determine the difference
  // between the up and down of this pixel
  double vertEnergy();
  
  // The energy of this pixel, found by taking the magnitude of horizontal and vertical energy
  double energy();
  
  // Modifies this pixel's fields using the given pixel, and updates the given pixel's
  // links accordingly as well
  void updateUp(IPixel pixel);
  
  void updateRight(IPixel pixel);
  
  void updateDown(IPixel pixel);
  
  void updateLeft(IPixel pixel);
  
  // Sets this pixel's fields using the given pixel, ignoring the links on the other pixel
  // Used as helpers for update methods
  void setUp(IPixel pixel);
  
  void setRight(IPixel pixel);
  
  void setDown(IPixel pixel);
  
  void setLeft(IPixel pixel);
  
  // Given a SeamInfo, sets this IPixel's SeamInfo field to refer to the given one
  void constructSeamInfo(SeamInfo info);
  
  // Returns the SeamInfo that corresponds to this IPixel
  SeamInfo seamInfo();
  
  // Checks if the corner IPixels of this IPixel can be reached from both directions,
  // demonstrating wellformedness (ex. up -> left == left -> up)
  boolean isWellFormed();
  
  // Method to determine if the given IPixel is from the same class as this IPixel
  boolean samePixel(IPixel other);
  
  // Helpers for samePixel, uses double dispatch to determine if the given IPixel is
  // from the same class as this IPixel
  boolean sameEdgePixel(EdgePixel other);
  
  boolean sameRegPixel(Pixel other);
  
  // Returns the total weight of this IPixel, using the SeamInfo that this IPixel refers to
  double totalWeight();
  
  //Returns a boolean describing whether or not this IPixel is part of the ImageDeques MinSeam
  boolean isMinSeam();
  
  //Sets this IPixel's minSeam field to the given boolean;
  void setMinSeam(boolean isMin);
  
  //reinserts this IPixel into the ImageDeque
  void reinit();
}

//To represent a Pixel on the outside border of an image
class EdgePixel implements IPixel {
  
  // Returns the corresponding IPixel above this IPixel 
  // Will always return an EdgePixel when called on an EdgePixel
  public IPixel upPixel() {
    return new EdgePixel();
  }
  
  // Returns the corresponding IPixel to the right of this IPixel 
  // Will always return an EdgePixel when called on an EdgePixel
  public IPixel rightPixel() {
    return new EdgePixel();
  }
  
  // Returns the corresponding IPixel below this IPixel 
  // Will always return an EdgePixel when called on an EdgePixel
  public IPixel downPixel() {
    return new EdgePixel();
  }
  
  // Returns the corresponding IPixel to the left of this IPixel 
  // Will always return an EdgePixel when called on an EdgePixel
  public IPixel leftPixel() {
    return new EdgePixel();
  }
  
  // Returns the corresponding IPixel at this IPixel's upLeft
  // Will always return an EdgePixel when called on an EdgePixel
  public IPixel upLeftPixel() {
    return new EdgePixel();
  }
  
  // Returns the corresponding IPixel at this IPixel's upRight
  // Will always return an EdgePixel when called on an EdgePixel
  public IPixel upRightPixel() {
    return new EdgePixel();
  }
  
  // Returns the corresponding IPixel at this IPixel's downRight
  // Will always return an EdgePixel when called on an EdgePixel
  public IPixel downRightPixel() {
    return new EdgePixel();
  }
  
  // Returns the corresponding IPixel at this IPixel's downLeft
  // Will always return an EdgePixel when called on an EdgePixel
  public IPixel downLeftPixel() {
    return new EdgePixel();
  }
  
  // Returns the color of this IPixel
  // Always black because EdgePixels are always black
  public Color color() {
    return Color.black;
  }
  
  // Modifies the color of this IPixel to be the given Color
  // Does not modify anything because EdgePixels are always black
  public void setColor(Color color) {
    return;
  }
  
  // Returns the brightness of this pixel, defined as the average of the RGB (out of 255)
  // divided by 255 to give a double between 0 and 1
  // edges are considered to be black (brightness of 0) for energy calculations, so returns 0
  public double brightness() {
    return 0;
  }
  
  // Returns the horizontal energy of this pixel, which uses an equation to determine the difference
  // between the left and the right of this pixel
  // Should never be called on EdgePixels, which are never weighed into calculating seams
  public double horEnergy() {
    return 0;
  }
  
  // Returns the vertical energy of this pixel, which uses an equation to determine the difference
  // between the up and down of this pixel
  // Should never be called on EdgePixels, which are never weighed into calculating seams
  public double vertEnergy() {
    return 0;
  }
  
  // The energy of this pixel, found by taking the magnitude of horizontal and vertical energy
  // Should never be called on EdgePixels, which are never weighed into calculating seams
  public double energy() {
    return 0;
  }
  
  // Modifies this pixel's up field using the given pixel, and updates the given pixel's
  // down to be this IPixel
  // Since EdgePixels have no fields, does not modify anything
  public void updateUp(IPixel pixel) {
    return;
  }
  
  // Modifies this pixel's right field using the given pixel, and updates the given pixel's
  // left to be this IPixel
  // Since EdgePixels have no fields, does not modify anything
  public void updateRight(IPixel pixel) {
    return;
  }
  
  // Modifies this pixel's down field using the given pixel, and updates the given pixel's
  // up to be this IPixel
  // Since EdgePixels have no fields, does not modify anything
  public void updateDown(IPixel pixel) {
    return;
  }
  
  // Modifies this pixel's left field using the given pixel, and updates the given pixel's
  // right to be this IPixel
  // Since EdgePixels have no fields, does not modify anything
  public void updateLeft(IPixel pixel) {
    return;
  }
  
  // Sets this pixel's up using the given pixel, ignoring the links on the other pixel
  // Used as helpers for update methods
  // Since EdgePixels have no fields, does not modify anything
  public void setUp(IPixel pixel) {
    return;
  }
  
  // Sets this pixel's right using the given pixel, ignoring the links on the other pixel
  // Used as helpers for update methods
  // Since EdgePixels have no fields, does not modify anything
  public void setRight(IPixel pixel) {
    return;
  }
  
  // Sets this pixel's down using the given pixel, ignoring the links on the other pixel
  // Used as helpers for update methods
  // Since EdgePixels have no fields, does not modify anything
  public void setDown(IPixel pixel) {
    return;
  }
  
  // Sets this pixel's left using the given pixel, ignoring the links on the other pixel
  // Used as helpers for update methods
  // Since EdgePixels have no fields, does not modify anything
  public void setLeft(IPixel pixel) {
    return;
  }
  
  // Given a SeamInfo, sets this IPixel's SeamInfo field to refer to the given one
  // EdgePixels do not have SeamInfo fields, does not modify anything
  public void constructSeamInfo(SeamInfo info) {
    return;
  }
  
  // Returns the SeamInfo that corresponds to this IPixel
  // Returns null because EdgePixels should never have seams
  public SeamInfo seamInfo() {
    return null;
  }
  
  // Checks if the corner IPixels of this IPixel can be reached from both directions,
  // demonstrating wellformedness (ex. up -> left == left -> up)
  // Returns true because EdgePixels do not point to any IPixels
  public boolean isWellFormed() {
    return true;
  }
  
  // Method to determine if the given IPixel is from the same class as this EdgePixel
  public boolean samePixel(IPixel other) {
    return other.sameEdgePixel(this);
  }
  
  // Method to determine if the given EdgePixel is from the same class as this EdgePixel
  // Since both this and the given are EdgePixels, returns true
  public boolean sameEdgePixel(EdgePixel other) {
    return true;
  }
  
  // Method to determine if the given Pixel is from the same class as this EdgePixel
  // Since the given is a Pixel and this is an EdgePixel, returns false
  public boolean sameRegPixel(Pixel other) {
    return false;
  }
  
  // Returns the total weight of this IPixel, using the SeamInfo that this IPixel refers to
  // Returns a placeholder integer instead, because the seam selection works by picking the lowest
  // totalWeight and the EdgePixel should never be selected
  public double totalWeight() {
    return 0;
  }
  
  //Returns whether or not this EdgePixel is part of a MinSeam (always false)
  public boolean isMinSeam() {
    return false;
  }
  
  //does nothing as this EdgePixel does not have a minSeam field;
  public void setMinSeam(boolean isMin) {
    return;
  }
  
  //does nothing as an EdgePixel will never be reinserted into the ImageDeque
  public void reinit() {}
}

//to represent a pixel that makes up a part of an image
class Pixel implements IPixel {
  IPixel up;
  IPixel right;
  IPixel down;
  IPixel left;
  Color color;
  SeamInfo seamInfo;
  boolean isMinSeam;
  
  Pixel(Color color) {
    this.color = color;
    this.isMinSeam = false;
  }
  
  // Returns the corresponding IPixel above this Pixel 
  public IPixel upPixel() {
    return this.up;
  }
  
  // Returns the corresponding IPixel to the right of this Pixel 
  public IPixel rightPixel() {
    return this.right;
  }
  
  // Returns the corresponding IPixel below this Pixel 
  public IPixel downPixel() {
    return this.down;
  }
  
  // Returns the corresponding IPixel to the left of this Pixel 
  public IPixel leftPixel() {
    return this.left;
  }
  
  // Returns the corresponding IPixel at this Pixel's upLeft
  public IPixel upLeftPixel() {
    return this.upPixel().leftPixel();
  }
  
  // Returns the corresponding IPixel at this Pixel's upRight
  public IPixel upRightPixel() {
    return this.upPixel().rightPixel();
  }
  
  // Returns the corresponding IPixel at this Pixel's downRight
  public IPixel downRightPixel() {
    return this.downPixel().rightPixel();
  }
  
  // Returns the corresponding IPixel at this Pixel's downLeft
  public IPixel downLeftPixel() {
    return this.downPixel().leftPixel();
  }
  
  // Returns the color of this IPixel
  public Color color() {
    return this.color;
  }
  
  // Modifies the color of this IPixel to be the given Color
  public void setColor(Color color) {
    this.color = color;
  }
  
  // Returns the brightness of this pixel, defined as the average of the RGB (out of 255)
  // divided by 255 to give a double between 0 and 1
  public double brightness() {
    return (((double) (this.color.getRed() + this.color.getBlue() + this.color.getGreen()) / 3)
        / 255);
  }
  
  // Returns the horizontal energy of this pixel, which uses an equation to determine the difference
  // between the left and the right of this pixel
  public double horEnergy() {
    return (this.upLeftPixel().brightness() + (2 * this.leftPixel().brightness())
        + this.downLeftPixel().brightness()) - (this.upRightPixel().brightness()
            + (2 * this.rightPixel().brightness()) + this.downRightPixel().brightness());
  }
  
  // Returns the vertical energy of this pixel, which uses an equation to determine the difference
  // between the up and down of this pixel
  public double vertEnergy() {
    return (this.upLeftPixel().brightness() + (2 * this.upPixel().brightness())
        + this.upRightPixel().brightness()) - (this.downRightPixel().brightness()
            + (2 * this.downPixel().brightness()) + this.downLeftPixel().brightness());
  }
  
  // The energy of this pixel, found by taking the magnitude of horizontal and vertical energy
  public double energy() {
    return Math.sqrt(Math.pow(this.horEnergy(), 2) + Math.pow(this.vertEnergy(), 2));
  }
  
  // Modifies this pixel's up field using the given pixel, and updates the given pixel's
  // down to be this IPixel
  public void updateUp(IPixel pixel) {
    this.up = pixel;
    pixel.setDown(this);
    
  }
  
  // Modifies this pixel's right field using the given pixel, and updates the given pixel's
  // left to be this IPixel
  public void updateRight(IPixel pixel) {
    this.right = pixel;
    pixel.setLeft(this);
  }
  
  // Modifies this pixel's down field using the given pixel, and updates the given pixel's
  // up to be this IPixel
  public void updateDown(IPixel pixel) {
    this.down = pixel;
    pixel.setUp(this);
  }
  
  // Modifies this pixel's left field using the given pixel, and updates the given pixel's
  // right to be this IPixel
  public void updateLeft(IPixel pixel) {
    this.left = pixel;
    pixel.setRight(this);
  }
  
  // Sets this pixel's up using the given pixel, ignoring the links on the other pixel
  // Used as helpers for update methods
  public void setUp(IPixel pixel) {
    this.up = pixel;
  }
  
  // Sets this pixel's right using the given pixel, ignoring the links on the other pixel
  // Used as helpers for update methods
  public void setRight(IPixel pixel) {
    this.right = pixel;
  }
  
  // Sets this pixel's down using the given pixel, ignoring the links on the other pixel
  // Used as helpers for update methods
  public void setDown(IPixel pixel) {
    this.down = pixel;
  }
  
  // Sets this pixel's left using the given pixel, ignoring the links on the other pixel
  // Used as helpers for update methods
  public void setLeft(IPixel pixel) {
    this.left = pixel;
  }
  
  // Given a SeamInfo, sets this IPixel's SeamInfo field to refer to the given one
  public void constructSeamInfo(SeamInfo info) {
    this.seamInfo = info;
  }
  
  // Returns the SeamInfo that corresponds to this IPixel
  public SeamInfo seamInfo() {
    return this.seamInfo;
  }
  
  // Checks if the corner IPixels of this IPixel can be reached from both directions,
  // demonstrating wellformedness (ex. up -> left == left -> up)
  public boolean isWellFormed() {
    return (this.upPixel().leftPixel().samePixel(this.leftPixel().upPixel()))
        && (this.downPixel().leftPixel().samePixel(this.leftPixel().downPixel()))
        && (this.upPixel().rightPixel().samePixel(this.rightPixel().upPixel()))
        && (this.downPixel().rightPixel().samePixel(this.rightPixel().downPixel()));
  }
  
  // Method to determine if the given IPixel is from the same class as this Pixel
  public boolean samePixel(IPixel other) {
    return other.sameRegPixel(this);
  }
  
  // Method to determine if the given EdgePixel is from the same class as this Pixel
  public boolean sameEdgePixel(EdgePixel other) {
    return false;
  }
  
  // Method to determine if the given Pixel is from the same class as this Pixel
  // Since both this and the given are Pixels, returns true
  public boolean sameRegPixel(Pixel other) {
    return this == other;
  }
  
  
  // Returns the total weight of this Pixel, using the SeamInfo that this Pixel refers to
  public double totalWeight() {
    return this.seamInfo.totalWeight();
  }
  
  //returns whether or not this Pixel is part of the minSeam
  public boolean isMinSeam() {
    return this.isMinSeam;
  }
  
  //Sets this Pixel's isMinSeam field to the given boolean
  public void setMinSeam(boolean isMin) {
    this.isMinSeam = isMin;
  }
  
  //reinserts this Pixel into the ImageDeque
  public void reinit() {
    this.setMinSeam(false);
    this.updateRight(this.rightPixel());
    this.updateLeft(this.leftPixel());
    this.updateDown(this.downPixel());
    this.updateUp(this.upPixel());
  }
}

//represents a function object that returns the color of the given Pixel
class GetNormalColor implements Function<IPixel, Color> {
  
  //applies this function object to the given pixel
  public Color apply(IPixel pixel) {
    if(pixel.isMinSeam()) {
      return Color.RED;
    }
    return pixel.color();
  }
}

//represents a function object that returns the grayscale color of the given Pixel
//based on its energy
class GetEnergyColor implements Function<IPixel, Color> {
  //applies this function object to the given pixel
  public Color apply(IPixel pixel) {
    if(pixel.isMinSeam()) {
      return Color.RED;
    }
    int scaledEnergy = (int) (59.2 * pixel.energy());
    return new Color(scaledEnergy, scaledEnergy, scaledEnergy);
  }
}

//represents a function object that returns the grayscale color of the given Pixel
//based on the total weight of its respective seam
class GetWeightColor implements Function<IPixel, Color> {
  double maxWeight;
  
  GetWeightColor(double maxWeight) {
    this.maxWeight = maxWeight;
  }
  
  //applies this function object to the given pixel
  public Color apply(IPixel pixel) {
    if(pixel.isMinSeam()) {
      return Color.RED;
    }
    int scaledWeight = (int) (255 * pixel.totalWeight() / this.maxWeight);
    return new Color(scaledWeight, scaledWeight, scaledWeight);
  }
}

// Compares the three IPixels to the left of this one (left, upLeft, downLeft) in order to find the IPixel
// whose seam has the lowest total weight, and returns that IPixel
class MinimumLeftPixel implements Function<IPixel, IPixel> {
  
  //applies this function object to the given pixel
  public IPixel apply(IPixel pixel) {
 
    if (!pixel.upLeftPixel().samePixel(new EdgePixel()) 
        && !pixel.downLeftPixel().samePixel(new EdgePixel())) {
      
      if (pixel.upLeftPixel().totalWeight() < pixel.leftPixel().totalWeight()) {
        
        if (pixel.upLeftPixel().totalWeight() < pixel.downLeftPixel().totalWeight()) {
          return pixel.upLeftPixel();
        }
        else {
          return pixel.downLeftPixel();
        }
      }
      
      if (pixel.leftPixel().totalWeight() < pixel.downLeftPixel().totalWeight()) {
        return pixel.leftPixel();
      }
      else {
        return pixel.downLeftPixel();
      }
    }
      
    else if (pixel.upLeftPixel().samePixel(new EdgePixel()) && !pixel.downLeftPixel().samePixel(new EdgePixel())) {
      
      if (pixel.leftPixel().totalWeight() < pixel.downLeftPixel().totalWeight()) {
        return pixel.leftPixel();
      }
      else {
        return pixel.downLeftPixel();
      }
      
    }
    
    else{
      
      if (pixel.leftPixel().totalWeight() < pixel.upLeftPixel().totalWeight()) {
        return pixel.leftPixel();
      }
      else {
        return pixel.upLeftPixel();
      }
      
    }
  }
}

// Compares the three IPixels above this one (up, upLeft, upRight) in order to find the IPixel
// whose seam has the lowest total weight, and returns that IPixel
class MinimumAbovePixel implements Function<IPixel, IPixel> {
  
  //applies this function object to the given pixel
  public IPixel apply(IPixel pixel) {
 
    if (!pixel.upLeftPixel().samePixel(new EdgePixel()) 
        && !pixel.upRightPixel().samePixel(new EdgePixel())) {
      
      if (pixel.upLeftPixel().totalWeight() < pixel.upPixel().totalWeight()) {
        
        if (pixel.upLeftPixel().totalWeight() < pixel.upRightPixel().totalWeight()) {
          return pixel.upLeftPixel();
        }
        else {
          return pixel.upRightPixel();
        }
      }
      
      if (pixel.upPixel().totalWeight() < pixel.upRightPixel().totalWeight()) {
        return pixel.upPixel();
      }
      else {
        return pixel.upRightPixel();
      }
    }
      
    else if (pixel.upLeftPixel().samePixel(new EdgePixel()) && !pixel.upRightPixel().samePixel(new EdgePixel())) {
      
      if (pixel.upPixel().totalWeight() < pixel.upRightPixel().totalWeight()) {
        return pixel.upPixel();
      }
      else {
        return pixel.upRightPixel();
      }
      
    }
    
    else{
      
      if (pixel.upPixel().totalWeight() < pixel.upLeftPixel().totalWeight()) {
        return pixel.upPixel();
      }
      else {
        return pixel.upLeftPixel();
      }
      
    }
  }
}

//represents an Iterator over IPixels
abstract class PixelIterator implements Iterator<IPixel> {
  IPixel curPixel;
  IPixel leftMost;
  
  
  PixelIterator(IPixel topLeft) {
    this.curPixel = topLeft;
    this.leftMost = topLeft;
  }
  
  //returns whether or not this Iterator has a next element to return
  public boolean hasNext() {
    return !this.nextPixel(curPixel).samePixel(new EdgePixel());
  }
  
  //returns the next IPixel in this Iterator
  public IPixel next() {
    if (!this.hasNext()) {
      throw new RuntimeException("Next not found");
    }
    curPixel = this.nextPixel(curPixel);
    return curPixel;
  }
  
  //returns the next IPixel based on the given pixel
  abstract IPixel nextPixel(IPixel curPixel);
  
  //returns a new PixelIterator based on this and the given pixel
  abstract PixelIterator thisIter(IPixel pixel);
}

//represents an Iterator that Iterates over a row of pixels
class RowIterator extends PixelIterator {
  RowIterator(IPixel topLeft) {
    super(topLeft);
  }
  
  //returns the pixel to the right of the given pixel
  IPixel nextPixel(IPixel curPixel) {
    return curPixel.rightPixel();
  }
  
  //returns a new RowIterator based on the given pixel
  PixelIterator thisIter(IPixel pixel) {
    return new RowIterator(pixel);
  }
}

//represents an Iterator that iterates over a column of pixels
class ColIterator extends PixelIterator {
  ColIterator(IPixel topLeft) {
    super(topLeft);
  }
  
  //returns the pixel below the given pixel
  IPixel nextPixel(IPixel curPixel) {
    return curPixel.downPixel();
  }
  
  //returns a new ColIterator based on the given pixel
  PixelIterator thisIter(IPixel pixel) {
    return new ColIterator(pixel);
  }
}

//represents an iterator that traverses through an ImageDeque
abstract class Deque2DIterator implements Iterator<IPixel> {
  Iterator<IPixel> iter1;
  Iterator<IPixel> iter2;
  IPixel curPixel;
  IPixel leftMost;
  boolean called;
  int row;
  int col;
  
  Deque2DIterator(IPixel topLeft) {
    this.curPixel = topLeft;
    this.leftMost = topLeft;
    this.called = false;
    this.row = 0;
    this.col = 0;
  }
  
  //returns whether or not this Iterator has a next pixel to return
  public boolean hasNext() {
   return iter1.hasNext() || iter2.hasNext();
  }
  
  //returns this Iterators next element
  public IPixel next() {
    
    if (!this.hasNext()) {
      throw new RuntimeException("Next not found");
    }
    if (!called) {
      this.called = true;
      return this.curPixel;
    }
    else if (!iter1.hasNext()) {
      this.row += 1;
      this.col = 0;
      this.leftMost = iter2.next();
      iter1 = this.thisIter1(this.leftMost);
      this.curPixel = this.leftMost;
    }
    else {
      this.col += 1;
      curPixel = iter1.next();
    }
    return curPixel;
  }
  
  abstract Iterator<IPixel> thisIter1(IPixel pixel);
}

//represents an iterator that traverses through an ImageDeque horizontally
class HorizontalIterator extends Deque2DIterator {
  
  HorizontalIterator(IPixel topLeft) {
    super(topLeft);
    this.iter1 = new RowIterator(topLeft);
    this.iter2 = new ColIterator(topLeft);
  }
  
  //returns a new RowIterator based on the given pixel
  Iterator<IPixel> thisIter1(IPixel pixel) {
    return new RowIterator(pixel);
  }
}

//represents an iterator that traverses through an ImageDeque vertically
class VerticalIterator extends Deque2DIterator {
  
  VerticalIterator(IPixel topLeft) {
    super(topLeft);
    this.iter1 = new ColIterator(topLeft);
    this.iter2 = new RowIterator(topLeft);
  }
  
  //returns a new ColIterator based on the given pixel
  Iterator<IPixel> thisIter1(IPixel pixel) {
    return new ColIterator(pixel);
  }
}

//represents a container that holds a SeamInfo and a boolean
//describing whether or not the seam is vertical or horizontal
class PrevSeamContainer {
  SeamInfo seam;
  boolean vertical;
  
  PrevSeamContainer(SeamInfo seam, boolean vertical) {
    this.seam = seam;
    this.vertical = vertical;
  }
  
  //returns whether or not this contains a vertical seam as
  //opposed to a horizontal seam
  boolean isVertical() {
    return this.vertical;
  }
  
  //returns the seam in this PrevSeamContainer
  SeamInfo seam() {
    return this.seam;
  }
}

//To represent, create, and edit the "2D Deque" or grid of IPixels
class ImageDeque {
  String file;
  FromFileImage image;
  IPixel topLeft;
  SeamInfo minSeam;
  int verticalSeamsRemoved;
  int horizontalSeamsRemoved;
  ArrayList<PrevSeamContainer> prevSeams;
  
  ImageDeque(String file) {
    this.file = file;
    this.image = new FromFileImage(file);
    this.topLeft = new Pixel(this.image.getColorAt(0, 0));
    this.verticalSeamsRemoved = 0;
    this.horizontalSeamsRemoved = 0;
    this.initialize();
    this.prevSeams = new ArrayList<PrevSeamContainer>();
  }
  
  //To get the current width of the ImageDeque taking into account
  //however many vertical seams have been removed.
  int getWidth() {
    return (int) image.getWidth() - verticalSeamsRemoved;
  }
  
  //To get the current height of the ImageDeque taking into account
  //however many horizontal seams have been removed.
  int getHeight() {
    return (int) image.getHeight() - horizontalSeamsRemoved;
  }
  
  //To determine if this ImageDeque is constructed correctly
  //and that the each Pixels references are consistent
  boolean wellFormed() {
    IPixel curPixel = this.topLeft;
    
    HorizontalIterator iter = new HorizontalIterator(this.topLeft);
    
    //iterates through the pixels in this ImageDeque
    while(iter.hasNext()) {
      
      curPixel = iter.next();
      if (!curPixel.isWellFormed()) {
        return false;
      }
    }
    
    return true;
  }
  
  //renders this ImageDeque as a WorldImage
  WorldScene renderImage(Function<IPixel, Color> getColor) {
    int width = this.getWidth();
    int height = this.getHeight();
    
    ComputedPixelImage returnImage = new ComputedPixelImage(width, height);
    
    IPixel curPixel = this.topLeft;
    
    HorizontalIterator iter = new HorizontalIterator(this.topLeft);
    
    //iterates through the ImageDeque
    while (iter.hasNext()) {
      
      curPixel = iter.next();
      
      returnImage.setPixel(iter.col, iter.row, getColor.apply(curPixel));
      
    }
    WorldScene scene = new WorldScene(width, height);
    scene.placeImageXY(returnImage, width / 2, height / 2);
    return scene;
  }
  
  //To render this ImageDeque as an image with normal coloration
  WorldScene renderImageNormal() {
    return renderImage(new GetNormalColor());
  }
  
  //To render this ImageDeque as an image based on its energy
  WorldScene renderImageEnergy() {
    return renderImage(new GetEnergyColor());
  }
  
  //To render this ImageDeque as an image based on its totalWeight
  WorldScene renderImageTotalWeight() {
    return renderImage(new GetWeightColor(this.maxTotalWeight()));
  }
  
  //to initialize the structure and pixel references of this ImageDeque
  void initialize() {
    int width = this.getWidth();
    int height = this.getHeight();
    IPixel prevPixel = new EdgePixel();
    IPixel prevUpPixel = new EdgePixel();
    IPixel curPixel = this.topLeft;
    IPixel leftMostPixel = this.topLeft;
    
    //to iterate through the rows of this ImageDeque
    for (int row = 0; row < height ; row += 1) {
      
      //to iterate through the columns of this ImageDeque
      for (int col = 0; col < width; col += 1) {
        
        curPixel = new Pixel(this.image.getColorAt(col, row));
        
        if (col == 0 && row == 0) {
          this.topLeft = curPixel;
        }
        
        if (col == 0) {
          leftMostPixel = curPixel;
        }
        
        curPixel.updateLeft(prevPixel);
        curPixel.updateUp(prevUpPixel);
        prevUpPixel = prevUpPixel.rightPixel();
        prevPixel = curPixel;
        
        if (col == width - 1) {
          curPixel.setRight(new EdgePixel());
          prevUpPixel = leftMostPixel;
          prevPixel = new EdgePixel();
        }
   
        if (row == height - 1) {
          curPixel.setDown(new EdgePixel());
        }
        
        
      } 
    }
    
  }
  
  //To initialize the respective vertical SeamInfo for each pixel in this ImageDeque
  void initSeamInfoVS() {
    initSeamInfo(new HorizontalIterator(this.topLeft), new MinimumAbovePixel());
  }
  
  //To initialize the respective horizontal SeamInfo for each pixel in this ImageDeque
  void initSeamInfoHS() {
    initSeamInfo(new VerticalIterator(this.topLeft), new MinimumLeftPixel());
  }
  
  //To initialize the SeamInfo for each pixel either horizontally or vertically
  //depending on the given iterator and function object
  void initSeamInfo(Iterator<IPixel> iter, Function<IPixel, IPixel> minimum) {
    
    //iterates through the ImageDeque using the given iterator
    //and constructs the SeamInfos using the given Function object
    while (iter.hasNext()) {
      
      IPixel curPixel = iter.next();
  
      IPixel minAbovePixel = minimum.apply(curPixel);
  
      curPixel.constructSeamInfo(new SeamInfo(curPixel, minAbovePixel.totalWeight()
          + curPixel.energy(), minAbovePixel.seamInfo()));
           
    }
  }
  
  //To get the vertical seam for this ImageDeque with the minimum totalWeight
  void getMinVerticalSeam() {
    this.initSeamInfoVS();
    this.getMinSeam(new RowIterator(this.topLeft), new ColIterator(this.topLeft));
  }
  
  //To get the horizontal seam for this ImageDeque with the minimum totalWeight
  void getMinHorizontalSeam() {
    this.initSeamInfoHS();
    this.getMinSeam(new ColIterator(this.topLeft), new RowIterator(this.topLeft));
  }
  
  //To get the seam for this ImageDeque with the minimum totalWeight
  //either horizontally or vertically depending on the given iterators
  void getMinSeam(PixelIterator iter1, PixelIterator iter2) {
    
    IPixel curPixel = this.topLeft;
    
    //iterates through the second given iterator
    while(iter2.hasNext()) {
      curPixel = iter2.next();
    }
    iter1 = iter1.thisIter(curPixel);
    this.minSeam = curPixel.seamInfo();
    
    //iterates through the first given iterator
    while(iter1.hasNext()) {
      curPixel = iter1.next();
      if (curPixel.totalWeight() < this.minSeam.totalWeight()) {
        this.minSeam = curPixel.seamInfo();
      }
    }
  }
  
  //EFFECT to mutate the color of every pixel in the minimum totalWeight seam
  //to be RED
  void redSeam() {
    SeamInfo curSeam = this.minSeam;
    
    //to iterate up through the seam until we reach the top of the ImageDeque
    while (curSeam != null) {
     
      curSeam.seamPixel().setMinSeam(true);
      curSeam = curSeam.nextSeam();
    }
  }
  
  //to remove the minimum weighted vertical seam from this ImageDeque
  void removeVerticalSeam() {
    this.initSeamInfoVS();
    this.getMinVerticalSeam();
    SeamInfo curSeam = this.minSeam;

    IPixel curPixel = curSeam.seamPixel();
    IPixel bottomLeftImportant = new EdgePixel();
    IPixel leftImportant = new EdgePixel();
    
    //to iterate through the rows of this ImageDeque
    for (int i = 0; i < this.getHeight(); i += 1) {
      
      curPixel.leftPixel().updateRight(curPixel.rightPixel());
      curPixel.rightPixel().updateLeft(curPixel.leftPixel());
    
      curSeam = curSeam.nextSeam();
      
      if (i != 0) {
        
        IPixel temp1 = leftImportant;
        IPixel temp2 = bottomLeftImportant;
        
        //to recur through all of the pixels to the right of the ones being
        //modified and update their up/down references
        while (!temp1.samePixel(new EdgePixel())) {
          temp1.updateDown(temp2);
          temp1 = temp1.rightPixel();
          temp2 = temp2.rightPixel();
        }
      }
      
      if (i == this.getHeight() - 1) {
        break;
      }
      
      if (curSeam.seamPixel() == curPixel.upPixel().leftPixel()) {
        bottomLeftImportant = curPixel.leftPixel();
        leftImportant = curSeam.seamPixel().rightPixel();
      }
      
      else if (curSeam.seamPixel() == curPixel.upPixel()) {
        bottomLeftImportant = curPixel.rightPixel();
        leftImportant = curSeam.seamPixel().rightPixel();
      }
      
      else {
        bottomLeftImportant = curPixel.rightPixel(); 
        leftImportant = curSeam.seamPixel().leftPixel();
      }
      curPixel = curSeam.seamPixel();

    }
    if (this.topLeft == curPixel) {
      this.topLeft = this.topLeft.rightPixel();
    }
    this.prevSeams.add(new PrevSeamContainer(this.minSeam, true));
    this.verticalSeamsRemoved += 1;
  }
  
//to remove the minimum weighted horizontal seam from this ImageDeque
  void removeHorizontalSeam() {
    this.initSeamInfoHS();
    this.getMinHorizontalSeam();
    SeamInfo curSeam = this.minSeam;

    IPixel curPixel = curSeam.seamPixel();
    IPixel upRightImportant = new EdgePixel();
    IPixel upImportant = new EdgePixel();
    
    //to iterate through the columns of this ImageDeque
    for (int i = 0; i < this.getWidth(); i += 1) {
      
      curPixel.upPixel().updateDown(curPixel.downPixel());
      curPixel.downPixel().updateUp(curPixel.upPixel());
    
      curSeam = curSeam.nextSeam();
      
      if (i != 0) {
        
        IPixel temp1 = upImportant;
        IPixel temp2 = upRightImportant;
        
        //to recur through all of the pixels to the bottom of the ones being
        //modified and update their left/right references
        while (!temp1.samePixel(new EdgePixel())) {
          temp1.updateRight(temp2);
          temp1 = temp1.downPixel();
          temp2 = temp2.downPixel();
        }
      }
      
      if (i == this.getWidth() - 1) {
        break;
      }
      
      if (curSeam.seamPixel() == curPixel.leftPixel().upPixel()) {
        upRightImportant = curPixel.upPixel();
        upImportant = curSeam.seamPixel().downPixel();
      }
      
      else if (curSeam.seamPixel() == curPixel.leftPixel()) {
        upRightImportant = curPixel.downPixel();
        upImportant = curSeam.seamPixel().downPixel();
      }
      
      else {
        upRightImportant = curPixel.downPixel(); 
        upImportant = curSeam.seamPixel().upPixel();
      }
      curPixel = curSeam.seamPixel();

    }
    
    if (this.topLeft == curPixel) {
      this.topLeft = this.topLeft.downPixel();
    }
    this.horizontalSeamsRemoved += 1;
    this.prevSeams.add(new PrevSeamContainer(this.minSeam, false));
  }
  
  
  //to insert the most recently removed Seam back into the ImageDeque
  void insertSeam() {
    if (this.prevSeams.size() == 0) {
      return;
    }
    else {
      PrevSeamContainer seamCont = this.prevSeams.remove(this.prevSeams.size() - 1);
      SeamInfo curSeam = seamCont.seam();
      if (seamCont.isVertical()) {
        this.verticalSeamsRemoved -= 1;
      }
      else {
        this.horizontalSeamsRemoved -= 1;
      }
      //to iterate through the pixels in the most recently removed Seam
      while(curSeam.nextSeam() != null) {
        IPixel curPixel = curSeam.seamPixel();
        curPixel.reinit();
        curSeam = curSeam.nextSeam();
      }
      
      IPixel curPixel = curSeam.seamPixel();
      curPixel.reinit();
    }
    
  }
  
  //To return the Seam with the maximum totalWeight in this ImageDeque
  double maxTotalWeight() {
    this.initSeamInfoVS();
    HorizontalIterator iter = new HorizontalIterator(this.topLeft);
    IPixel curPixel = this.topLeft;
    double maxWeight = 0;
    //to iterate horizontally through the ImageDeque
    while(iter.hasNext()) {
      curPixel = iter.next();
      if (curPixel.totalWeight() > maxWeight) {
        maxWeight = curPixel.totalWeight();
      }
    }
    return maxWeight;
  }
}
     
//to represent the information for a particular seam
class SeamInfo {
  
  IPixel pixel;
  double totalWeight;
  SeamInfo cameFrom;
  
  SeamInfo(IPixel pixel, double totalWeight, SeamInfo cameFrom) {
    
    this.pixel = pixel;
    this.totalWeight = totalWeight;
    this.cameFrom = cameFrom;
  }
  
  //to return the totalWeight of this SeamInfo
  double totalWeight() {
    return this.totalWeight;
  }
  
  //to return the next "part" of this seam/the seamInfo that is above this SeamInfo
  SeamInfo nextSeam() {
    return this.cameFrom;
  }
  
  //returns the pixel that corresponds to this SeamInfo
  IPixel seamPixel() {
    return this.pixel;
  }
}


//to represent a mutable world containing an ImageDeque for big bang
class SeamWorld extends javalib.impworld.World {
  
  ImageDeque deque;
  boolean redSeamExists;
  boolean vertical;
  boolean ticking;
  int initWidth;
  double randomNum;
  int colorMode;
  
  SeamWorld(ImageDeque deque) {
    this.deque = deque;
    this.initWidth = deque.getWidth();
    this.redSeamExists = false;
    this.ticking = true;
    this.randomNum = 0;
    this.colorMode = 0;
  }
  
  //to make a scene to be given to big bang
  public WorldScene makeScene() {
    if (this.colorMode == 0) {
      return this.deque.renderImageNormal();
    }
    else if (this.colorMode == 1) {
      return this.deque.renderImageEnergy();
    }
    else if (this.colorMode == 2) {
      return this.deque.renderImageTotalWeight();
    }
    return this.deque.renderImageNormal();
  }
  
  //to randomly choose whether or not to remove a horizontal seam or
  //vertical seam on each tick of big bang
  public void onTick() {
    if (this.randomNum < .5) {
      this.horizontalTick();
    }
    else {
      this.verticalTick();
    }
  }
  
  //to make a horizontal redSeam or remove the current redSeam
  //based on whether or not the big bang is paused and whether
  //or not a redSeam already exists
  void horizontalTick() {
    if (this.ticking) {
      if (!this.redSeamExists) {
        this.deque.initSeamInfoHS();
        this.deque.getMinHorizontalSeam();
        this.deque.redSeam();
        this.redSeamExists = true;
        this.vertical = false;
      }
      
      else {
        this.deque.removeHorizontalSeam();
        this.redSeamExists = false;
        this.randomNum = Math.random();
      }
    }
  }
  
  //to make a vertical redSeam or remove the current redSeam
  //based on whether or not the big bang is paused and whether
  //or not a redSeam already exists
  void verticalTick() {
    if (this.ticking) {
      if (!this.redSeamExists) {
        this.deque.initSeamInfoVS();
        this.deque.getMinVerticalSeam();
        this.deque.redSeam();
        this.redSeamExists = true;
        this.vertical = true;
      }
      
      else {
        this.deque.removeVerticalSeam();
        this.redSeamExists = false;
        this.randomNum = Math.random();
      }
    }
  }
  
  // checks if the visualization is over
  public boolean shouldWorldEnd() {
    if (this.deque.getWidth() <= 1 || this.deque.getHeight() <= 1) {
      this.deque.renderImageNormal().saveImage("finalImage.png");
      return true;
    }
    
    else {
      return false;
    }
  }
  
  
  
  
  //to handle key press events for big bang:
  //the SPACE key pauses or continues the program
  //the "n" key sets the color mode of the image to normal
  //the "e" key sets the color mode of the image to energy
  //the "w" key sets the color mode of the image to weighted
  //the "v" key removes a vertical seam if the program is paused
  //the "h" key removes a horizontal seam if the program is paused
  //the "r" key reinserts the most recently removed seam so long as the
  //program is paused
  public void onKeyEvent(String key) {
    
    if (key.equals(" ")) {
      if (this.redSeamExists) {
        if (this.vertical) {
          this.deque.removeVerticalSeam();
        }
        else {
          this.deque.removeHorizontalSeam();
        }
        this.redSeamExists = false;
      }
      this.ticking = !this.ticking;
    }

    if (key.equals("n")) {
      this.colorMode = 0;
    }
    if (key.equals("e")) {
      this.colorMode = 1;
    }
    if (key.equals("w")) {
      this.colorMode = 2;
    }
    if (key.equals("v")) {
      if (!this.ticking) {
        this.deque.removeVerticalSeam();
      }
    }
    
    if (key.equals("h")) {
      if (!this.ticking) {
        this.deque.removeHorizontalSeam();
      }
    }
    
    if (key.equals("r")) {
      if (!this.ticking) {
        this.deque.insertSeam();
      }
    }
    
  }
  
}

class ExamplesSeam {
  
  ImageDeque deque1;
  ImageDeque deque2;
  ImageDeque deque3;
  ImageDeque deque4;
  ImageDeque deque5;
  ImageDeque deque6;
  ImageDeque deque7;
  ImageDeque deque8;
  ImageDeque deque9;
  ImageDeque deque2copy;
  IPixel pixel1;
  IPixel edgePixel;
  SeamInfo seam1;
  
  public void init() {
    this.deque1 = new ImageDeque("fruits.jpg");
    this.deque2 = new ImageDeque("balloons.jpg");
    this.deque3 = new ImageDeque("tinyPic.png");
    this.deque4 = new ImageDeque("tinyPicRemoved.jpg");
    this.deque5 = new ImageDeque("fruitsRemoved.png");
    this.deque6 = new ImageDeque("tinyImage.png");
    this.deque7 = new ImageDeque("bottomright.png");
    this.deque8 = new ImageDeque("bottomrightRemoved.png");
    this.deque9 = new ImageDeque("tinyPicRemovedHoriz.jpg");
    this.deque2copy = new ImageDeque("balloons.jpg");
    this.pixel1 = new Pixel(Color.WHITE);
    this.pixel1.setLeft(new EdgePixel());
    this.pixel1.setUp(new EdgePixel());
    this.pixel1.setDown(new EdgePixel());
    this.pixel1.setRight(new EdgePixel());
    this.edgePixel = new EdgePixel();
    this.seam1 = new SeamInfo(pixel1, 0.0, null);
  }
  
  public void testBigBang(Tester t) {
    this.init();
    SeamWorld myWorld = new SeamWorld(deque1);
    int worldWidth = deque1.getWidth();
    int worldHeight = deque1.getHeight();
    double tickRate = 0.001;
    myWorld.bigBang(worldWidth, worldHeight, tickRate);
  }
  
  public void testDirections(Tester t) {
    
    //Test looking at neighbors of directions
    this.init();
    IPixel  topLeft = this.deque3.topLeft;
    t.checkExpect(topLeft.leftPixel(), new EdgePixel());
    t.checkExpect(topLeft.upPixel(), new EdgePixel());
    t.checkExpect(topLeft.rightPixel().leftPixel(), topLeft);
    t.checkExpect(topLeft.downPixel().upPixel(), topLeft);
    t.checkExpect(topLeft.downRightPixel().upLeftPixel(), topLeft);
    
    IPixel middle = topLeft.downRightPixel();
    t.checkExpect(middle.leftPixel().rightPixel(), middle);
    t.checkExpect(middle.upPixel().downPixel(), middle);
    t.checkExpect(middle.upRightPixel().downLeftPixel(), middle);
    t.checkExpect(middle.downLeftPixel().upRightPixel(), middle);
    t.checkExpect(middle.downRightPixel().upLeftPixel(), middle);
    t.checkExpect(middle.upLeftPixel().downRightPixel(), middle);
    
    IPixel bottomRight = middle.downRightPixel();
    t.checkExpect(bottomRight.rightPixel(), new EdgePixel());
    t.checkExpect(bottomRight.downPixel(), new EdgePixel());
    
    //Tests for edges
    t.checkExpect(edgePixel.upPixel(), new EdgePixel());
    t.checkExpect(edgePixel.downPixel(), new EdgePixel());
    t.checkExpect(edgePixel.leftPixel(), new EdgePixel());
    t.checkExpect(edgePixel.rightPixel(), new EdgePixel());
    t.checkExpect(edgePixel.upRightPixel(), new EdgePixel());
    t.checkExpect(edgePixel.upLeftPixel(), new EdgePixel());
    t.checkExpect(edgePixel.downRightPixel(), new EdgePixel());
    t.checkExpect(edgePixel.downLeftPixel(), new EdgePixel());
    
    t.checkExpect(middle.isWellFormed(), true);
    t.checkExpect(topLeft.isWellFormed(), true);
    
    this.pixel1.setUp(edgePixel);
    this.pixel1.setLeft(edgePixel);
    this.pixel1.setDown(edgePixel);
    this.pixel1.setRight(edgePixel);
    t.checkExpect(pixel1.isWellFormed(), true);
  }
  
  public void testUpdates(Tester t) {
    
    //Update right
    this.init();
    IPixel topLeft = this.deque3.topLeft;
    IPixel topMiddle = topLeft.rightPixel();
    IPixel topRight = topMiddle.rightPixel();

    t.checkExpect(topLeft.rightPixel(), topMiddle);
    t.checkExpect(topMiddle.leftPixel(), topLeft);
    topLeft.updateRight(topRight);
    
    t.checkExpect(topLeft.rightPixel(), topRight);
    t.checkExpect(topRight.leftPixel(), topLeft);
    
    //Update left  
    this.init();
    topLeft = this.deque3.topLeft;
    topMiddle = topLeft.rightPixel();
    topRight = topMiddle.rightPixel();
    
    t.checkExpect(topRight.leftPixel(), topMiddle);
    t.checkExpect(topMiddle.rightPixel(), topRight);
    topRight.updateLeft(topLeft);
    
    t.checkExpect(topLeft.rightPixel(), topRight);
    t.checkExpect(topRight.leftPixel(), topLeft);
    
    //Update down
    this.init();
    topLeft = this.deque3.topLeft;
    IPixel leftMiddle = topLeft.downPixel();
    IPixel downLeft = leftMiddle.downPixel();

    t.checkExpect(topLeft.downPixel(), leftMiddle);
    t.checkExpect(leftMiddle.upPixel(), topLeft);
    topLeft.updateDown(downLeft);
    
    t.checkExpect(topLeft.downPixel(), downLeft);
    t.checkExpect(downLeft.upPixel(), topLeft);
    
    //Update up  
    this.init();
    topLeft = this.deque3.topLeft;
    leftMiddle = topLeft.downPixel();
    downLeft = leftMiddle.downPixel();

    t.checkExpect(downLeft.upPixel(), leftMiddle);
    t.checkExpect(leftMiddle.downPixel(), downLeft);
    downLeft.updateUp(topLeft);
    
    t.checkExpect(topLeft.downPixel(), downLeft);
    t.checkExpect(downLeft.upPixel(), topLeft);
    
  }
  
  public void testSets(Tester t) {
    
    //Set right
    this.init();
    IPixel topLeft = this.deque3.topLeft;
    IPixel topMiddle = topLeft.rightPixel();
    IPixel topRight = topMiddle.rightPixel();

    t.checkExpect(topLeft.rightPixel(), topMiddle);
    t.checkExpect(topMiddle.leftPixel(), topLeft);
    topLeft.setRight(topRight);
    
    t.checkExpect(topLeft.rightPixel(), topRight);
    t.checkExpect(topRight.leftPixel().equals(topLeft), false);
    
    //Set left  
    this.init();
    topLeft = this.deque3.topLeft;
    topMiddle = topLeft.rightPixel();
    topRight = topMiddle.rightPixel();
    
    t.checkExpect(topRight.leftPixel(), topMiddle);
    t.checkExpect(topMiddle.rightPixel(), topRight);
    topRight.setLeft(topLeft);
    
    t.checkExpect(topLeft.rightPixel().equals(topRight), false);
    t.checkExpect(topRight.leftPixel(), topLeft);
    
    //Set down
    this.init();
    topLeft = this.deque3.topLeft;
    IPixel leftMiddle = topLeft.downPixel();
    IPixel downLeft = leftMiddle.downPixel();

    t.checkExpect(topLeft.downPixel(), leftMiddle);
    t.checkExpect(leftMiddle.upPixel(), topLeft);
    topLeft.setDown(downLeft);
    
    t.checkExpect(topLeft.downPixel(), downLeft);
    t.checkExpect(downLeft.upPixel().equals(topLeft), false);
    
    //Set up  
    this.init();
    topLeft = this.deque3.topLeft;
    leftMiddle = topLeft.downPixel();
    downLeft = leftMiddle.downPixel();

    t.checkExpect(downLeft.upPixel(), leftMiddle);
    t.checkExpect(leftMiddle.downPixel(), downLeft);
    downLeft.setUp(topLeft);
    
    t.checkExpect(topLeft.downPixel().equals(downLeft), false);
    t.checkExpect(downLeft.upPixel(), topLeft);
  }
  
  public void testConstructSeamInfoTotalWeight(Tester t) {
    this.init();
    this.pixel1.constructSeamInfo(seam1);
    t.checkExpect(pixel1.seamInfo(), seam1);
    
  }
  
  public void testTotalWeightPixel(Tester t) {
    this.init();
    this.deque3.initSeamInfoVS();
    this.pixel1.constructSeamInfo(seam1);
    t.checkExpect(pixel1.seamInfo(), seam1);
    
    IPixel topLeft = this.deque3.topLeft;
    IPixel leftMiddle = topLeft.downPixel();
    t.checkExpect(this.pixel1.totalWeight(), 0.0);
    t.checkExpect(leftMiddle.totalWeight(), 2.0);
  }
  
  public void testSameMethods(Tester t) {
    this.init();
    IPixel topLeft = this.deque3.topLeft;
    
    t.checkExpect(this.edgePixel.samePixel(new EdgePixel()), true);
    t.checkExpect(topLeft.samePixel(topLeft), true);
    t.checkExpect(this.edgePixel.samePixel(topLeft), false);
    t.checkExpect(topLeft.samePixel(edgePixel), false);
    t.checkExpect(this.edgePixel.sameEdgePixel(new EdgePixel()), true);
    t.checkExpect(topLeft.sameRegPixel((Pixel) topLeft), true);
    t.checkExpect(topLeft.sameEdgePixel(new EdgePixel()), false);
    t.checkExpect(this.edgePixel.sameRegPixel((Pixel) topLeft), false);
  }
  
  public void testMinSeam(Tester t) {
    this.init();
    t.checkExpect(this.pixel1.isMinSeam(), false);
    this.pixel1.setMinSeam(true);
    t.checkExpect(this.pixel1.isMinSeam(), true);
    IPixel curPixel = this.deque7.topLeft.downPixel();
    this.deque7.getMinHorizontalSeam();
    this.deque7.redSeam();
    t.checkExpect(curPixel.isMinSeam(), true);
  }
  
  public void testGetNormalColor(Tester t) {
    this.init();
    t.checkExpect(new GetNormalColor().apply(this.pixel1), Color.WHITE);
    this.pixel1.setMinSeam(true);
    t.checkExpect(new GetNormalColor().apply(this.pixel1), Color.RED);
    this.pixel1.setMinSeam(false);
    t.checkExpect(new GetNormalColor().apply(this.pixel1), Color.WHITE);
  }
  
  public void testGetEnergyColor(Tester t) {
    init();
    t.checkExpect(new GetEnergyColor().apply(this.pixel1), Color.BLACK);
    this.pixel1.setMinSeam(true);
    t.checkExpect(new GetEnergyColor().apply(this.pixel1), Color.RED);
    
    IPixel topLeft = this.deque2.topLeft;
    t.checkExpect(new GetEnergyColor().apply(topLeft), new Color(94, 94, 94));
    t.checkExpect(new GetNormalColor().apply(topLeft), new Color(216, 13, 56));
  }
  
  //Changed
  public void testGetWidthHeight(Tester t) {
    this.init();
    this.deque2.initSeamInfoVS();
    t.checkExpect(this.deque2.getWidth(), 800);
    t.checkExpect(this.deque2.getHeight(), 343);
    this.deque2.removeVerticalSeam();
    t.checkExpect(this.deque2.getWidth(), 799);
    t.checkExpect(this.deque2.getHeight(), 343);
    this.deque2.initSeamInfoHS();
    this.deque2.removeHorizontalSeam();
    t.checkExpect(this.deque2.getWidth(), 799);
    t.checkExpect(this.deque2.getHeight(), 342);
    this.deque2.insertSeam();
    t.checkExpect(this.deque2.getWidth(), 799);
    t.checkExpect(this.deque2.getHeight(), 343);
    this.deque2.insertSeam();
    t.checkExpect(this.deque2.getWidth(), 800);
    t.checkExpect(this.deque2.getHeight(), 343);
  }
  
  public void testInitializedDequeWellFormed(Tester t) {
    this.init();
    t.checkExpect(this.deque1.wellFormed(), true);
    this.deque1.topLeft.setRight(this.deque1.topLeft.rightPixel().rightPixel());
    t.checkExpect(this.deque1.wellFormed(), false);
    this.init();
    this.deque1.topLeft.rightPixel().downPixel().setDown(this.deque1.topLeft);
    t.checkExpect(this.deque1.wellFormed(), false);
    this.init();
    this.deque1.topLeft.rightPixel().downPixel().setUp(this.deque1.topLeft);
    t.checkExpect(this.deque1.wellFormed(), false);
    this.init();
    this.deque1.topLeft.rightPixel().downPixel().setLeft(this.deque1.topLeft);
    t.checkExpect(this.deque1.wellFormed(), false);
  }
  
  public void testRenderImage(Tester t) {
    this.init();
    ComputedPixelImage returnImage = new ComputedPixelImage(3, 3);
    Color color;
    for (int row = 0; row < 3; row += 1) {
      
      for (int col = 0; col < 3; col += 1) {
        if (col == 0) {
          color = Color.WHITE;
        }
        else if (col == 1) {
          color = Color.BLACK;
        }
        else {
          color = new Color(133, 133, 133);
        }
        returnImage.setPixel(col, row, color);
      }
    }
    WorldScene testScene = new WorldScene(3, 3);
    testScene.placeImageXY(returnImage, 1, 1);

    t.checkExpect(this.deque3.renderImageNormal(), testScene);
    
  }
  
  //Changed
  public void testInitSeamInfo(Tester t) {
    this.init();
    this.deque3.initSeamInfoVS();
    IPixel curPixel = this.deque3.topLeft;
    IPixel leftMost = curPixel;
    
    for (int r = 0; r <= this.deque3.getHeight() - 1; r += 1) {
    
      for (int c = 0; c <= this.deque3.getWidth() - 1; c += 1) {
        
        t.checkExpect(curPixel.seamInfo() instanceof SeamInfo, true);
        if (c == this.deque3.getWidth() - 1) {
          curPixel = leftMost.downPixel();
          leftMost = curPixel;
        }
        else {
          curPixel = curPixel.rightPixel();
        }
      }
    }
    
    this.deque3.initSeamInfoHS();
    curPixel = this.deque3.topLeft;
    leftMost = curPixel;
    
    for (int r = 0; r <= this.deque3.getHeight() - 1; r += 1) {
      
      for (int c = 0; c <= this.deque3.getWidth() - 1; c += 1) {
        
        t.checkExpect(curPixel.seamInfo() instanceof SeamInfo, true);
        if (c == this.deque3.getWidth() - 1) {
          curPixel = leftMost.downPixel();
          leftMost = curPixel;
        }
        else {
          curPixel = curPixel.rightPixel();
        }
      }
    }
    
  }
  
  //Changed
  public void testGetMinSeam(Tester t) {
    this.init();
    this.deque3.getMinVerticalSeam();
    IPixel bottomRight = this.deque3.topLeft.rightPixel().rightPixel();
    bottomRight = bottomRight.downPixel().downPixel();
    SeamInfo minSeam = this.deque3.minSeam;
    
    for (int i = 0; i < 3; i += 1) {
      t.checkExpect(minSeam.seamPixel(), bottomRight);
      bottomRight = bottomRight.upPixel();
      minSeam = minSeam.nextSeam();
    }
    
    this.deque3.getMinHorizontalSeam();
    minSeam = this.deque3.minSeam;
    IPixel middleRight = this.deque3.topLeft.rightPixel().rightPixel();
    middleRight = middleRight.downPixel();
    
    for (int i = 0; i < 3; i += 1) {
      t.checkExpect(minSeam.seamPixel(), middleRight);
      middleRight = middleRight.leftPixel();
      minSeam = minSeam.nextSeam();
    }
  }
  
  //Changed
  public void testRedSeam(Tester t) {
    this.init();
    this.deque3.getMinVerticalSeam();
    IPixel bottomRight = this.deque3.topLeft.rightPixel().rightPixel();
    bottomRight = bottomRight.downPixel().downPixel();
    this.deque3.redSeam();
    
    for (int i = 0; i < 3; i += 1) {
      t.checkExpect(bottomRight.isMinSeam(), true);
      bottomRight = bottomRight.upPixel();
    }
    
    this.deque3.getMinHorizontalSeam();
    IPixel middleRight = this.deque3.topLeft.rightPixel().rightPixel();
    middleRight = middleRight.downPixel();
    this.deque3.redSeam();
    
    for (int i = 0; i < 3; i += 1) {
      t.checkExpect(middleRight.isMinSeam(), true);
      middleRight = middleRight.leftPixel();
    }
  }
  
  //Changed
  public void testRemoveSeam(Tester t) {
    this.init();
    this.deque3.getMinVerticalSeam();
    this.deque1.getMinVerticalSeam();
    this.deque3.removeVerticalSeam();
    this.deque1.removeVerticalSeam();
    t.checkExpect(this.deque1.wellFormed(), true);
    t.checkExpect(this.deque3.wellFormed(), true);
    t.checkExpect(this.deque3.renderImageNormal(), this.deque4.renderImageNormal());
    t.checkExpect(this.deque1.renderImageNormal(), this.deque5.renderImageNormal());
    
    this.deque7.getMinHorizontalSeam();
    this.deque7.removeHorizontalSeam();
    t.checkExpect(this.deque7.wellFormed(), true);
    t.checkExpect(this.deque7.renderImageNormal(), this.deque8.renderImageNormal());
    
  }
  
  //Changed
  public void testSeamPixel(Tester t) {
    this.init();
    this.deque3.getMinVerticalSeam();
    SeamInfo minSeam = this.deque3.minSeam;
    IPixel bottomRight = minSeam.seamPixel();
    
    for (int i = 0; i < this.deque3.getHeight(); i += 1) {
      t.checkExpect(bottomRight, minSeam.seamPixel());
      bottomRight = bottomRight.upPixel();
      minSeam = minSeam.nextSeam();
    }
    
    this.deque3.getMinHorizontalSeam();
    minSeam = this.deque3.minSeam;
    IPixel middleRight = this.deque3.topLeft.rightPixel().rightPixel();
    middleRight = middleRight.downPixel();
    
    for (int i = 0; i < this.deque3.getWidth() - 1; i += 1) {
      t.checkExpect(middleRight, minSeam.seamPixel());
      middleRight = middleRight.leftPixel();
      minSeam = minSeam.nextSeam();
    }
  }
  
  //Changed
  public void testNextSeam(Tester t) {
    this.init();
    this.deque3.getMinVerticalSeam();
    SeamInfo minSeam = this.deque3.minSeam;
    IPixel bottomRight = minSeam.seamPixel();
    
    for (int i = 0; i < this.deque3.getHeight() - 1; i += 1) {
      t.checkExpect(bottomRight.upPixel(), minSeam.nextSeam().seamPixel());
      bottomRight = bottomRight.upPixel();
      minSeam = minSeam.nextSeam();
    }
    
    this.deque3.getMinHorizontalSeam();
    minSeam = this.deque3.minSeam;
    IPixel middleRight = this.deque3.topLeft.rightPixel().rightPixel();
    middleRight = middleRight.downPixel();
    
    for (int i = 0; i < this.deque3.getWidth() - 1; i += 1) {
      t.checkExpect(middleRight.leftPixel(), minSeam.nextSeam().seamPixel());
      middleRight = middleRight.leftPixel();
      minSeam = minSeam.nextSeam();
    }
  }
  
  public void testTotalWeight(Tester t) {
    this.init();
    this.deque3.initSeamInfoVS();
    IPixel leftPixel = this.deque3.topLeft.downPixel();
    SeamInfo thisSeam = leftPixel.seamInfo();
    
    for (int i = 0; i <= this.deque3.getWidth() - 1; i += 1) {
      t.checkExpect(thisSeam.totalWeight(), 
          thisSeam.seamPixel().energy() + thisSeam.nextSeam().seamPixel().energy());
      leftPixel = leftPixel.rightPixel();
      thisSeam = leftPixel.seamInfo();
    }
  }
  
  //Changed
  public void testOnTick(Tester t) {
    this.init();
    this.deque3.initSeamInfoVS();
    this.deque4.initSeamInfoVS();
    
    SeamWorld w = new SeamWorld(this.deque3);
    t.checkExpect(w.ticking, true);
    t.checkExpect(w.initWidth, 3);
    w.onTick();
    
    t.checkExpect(w.ticking, true);
    t.checkExpect(w.initWidth, 3);
    w.onTick();
    
    t.checkExpect(w.ticking, true);
    t.checkOneOf("testOnTick", w.makeScene(), this.deque4.renderImageNormal(),
        this.deque9.renderImageNormal());
  }
  
  //Changed
  public void testMakeScene(Tester t) {
    this.init();
    SeamWorld w = new SeamWorld(this.deque3);
    t.checkExpect(w.makeScene(), this.deque3.renderImageNormal());
    
    SeamWorld w2 = new SeamWorld(this.deque2);
    t.checkExpect(w2.makeScene(), this.deque2.renderImageNormal());
    
    w.onKeyEvent("e");
    t.checkExpect(w.makeScene(), this.deque3.renderImageEnergy());
    
    w.onKeyEvent("w");
    t.checkExpect(w.makeScene(), this.deque3.renderImageTotalWeight());
  }
  
  //Changed
  public void testOnKeyEvent(Tester t) {
    this.init();
    SeamWorld w = new SeamWorld(this.deque3);
    t.checkExpect(w.ticking, true);
    t.checkExpect(w.initWidth, 3);
    
    w.onKeyEvent("p");
    t.checkExpect(w.ticking, true);
    
    w.onKeyEvent(" ");
    t.checkExpect(w.ticking, false);
    
    w.onKeyEvent("2");
    t.checkExpect(w.ticking, false);
    
    w.onKeyEvent(" ");
    t.checkExpect(w.ticking, true);
    
    w.onKeyEvent("n");
    t.checkExpect(w.colorMode, 0);
    
    w.onKeyEvent("e");
    t.checkExpect(w.colorMode, 1);
    
    w.onKeyEvent("w");
    t.checkExpect(w.colorMode, 2);
    
    w.onKeyEvent(" ");
    WorldScene image = w.makeScene();
    int height = image.height;
    int width = image.width;
    w.onKeyEvent("h");
    w.onKeyEvent("v");
    WorldScene image2 = w.makeScene();
    t.checkExpect(height - 1, image2.height);
    t.checkExpect(width - 1, image2.width);
    w.onKeyEvent("r");
    w.onKeyEvent("r");
    WorldScene image3 = w.makeScene();
    t.checkExpect(width, image3.width);
    t.checkExpect(height, image3.height);
  }

  //new test
  public void testInsertSeam(Tester t) {
    this.init();
    t.checkExpect(this.deque2, this.deque2copy);
    this.deque2.getMinVerticalSeam();
    this.deque2.removeVerticalSeam();
    this.deque2.insertSeam();
    t.checkExpect(this.deque2.renderImageNormal(), this.deque2copy.renderImageNormal());
    this.deque2.getMinHorizontalSeam();
    this.deque2.removeHorizontalSeam();
    this.deque2.insertSeam();
    t.checkExpect(this.deque2.renderImageNormal(), this.deque2copy.renderImageNormal());
    
  }
  
  //new test
  public void testReinit(Tester t) {

    this.init();
    IPixel curPixel = this.deque7.topLeft.downPixel();
    this.deque7.getMinHorizontalSeam();
    t.checkExpect(curPixel.rightPixel().leftPixel(), curPixel);
    this.deque7.removeHorizontalSeam();
    t.checkExpect(curPixel.rightPixel().leftPixel().samePixel(curPixel), false);
    curPixel.reinit();
    t.checkExpect(curPixel.rightPixel().leftPixel(), curPixel);
  }
  
  //new test
  public void testGetMinAbove(Tester t) {
    this.init();
    t.checkExpect(new MinimumAbovePixel().apply(this.deque7.topLeft), new EdgePixel());
    this.deque7.initSeamInfoVS();
    t.checkExpect(new MinimumAbovePixel().apply(this.deque7.topLeft.downPixel()), this.deque7.topLeft.rightPixel());
  }
  
  //new test
  public void testGetMinLeft(Tester t) {
    this.init();
    t.checkExpect(new MinimumLeftPixel().apply(this.deque7.topLeft), new EdgePixel());
    this.deque7.initSeamInfoHS();
    t.checkExpect(new MinimumLeftPixel().apply(this.deque7.topLeft.rightPixel()), this.deque7.topLeft.downPixel());
  }
  
  //new test
  public void testRowIterator(Tester t) {
    this.init();
    RowIterator rowIter = new RowIterator(this.deque7.topLeft);
    t.checkExpect(rowIter.hasNext(), true);
    t.checkExpect(rowIter.next(), this.deque7.topLeft.rightPixel());
    rowIter.next();
    rowIter.next();
    t.checkExpect(rowIter.hasNext(), false);
  }
  
  //new test
  public void testColIterator(Tester t) {

    this.init();
    ColIterator colIter = new ColIterator(this.deque7.topLeft);
    t.checkExpect(colIter.hasNext(), true);
    t.checkExpect(colIter.next(), this.deque7.topLeft.downPixel());
    colIter.next();
    t.checkExpect(colIter.hasNext(), false);
  }

  //new test
  public void testHorizontalIterator(Tester t) {
    this.init();
    IPixel curPixel = this.deque7.topLeft;
    HorizontalIterator iter = new HorizontalIterator(curPixel);
    t.checkExpect(iter.hasNext(), true);
    t.checkExpect(iter.next(), curPixel);
    t.checkExpect(iter.next(), curPixel.rightPixel());
    t.checkExpect(iter.thisIter1(curPixel), new RowIterator(curPixel));
  }
  
  //new test
  public void testVerticalIterator(Tester t) {
    this.init();
    IPixel curPixel = this.deque7.topLeft;
    VerticalIterator iter = new VerticalIterator(curPixel);
    t.checkExpect(iter.hasNext(), true);
    t.checkExpect(iter.next(), curPixel);
    t.checkExpect(iter.next(), curPixel.downPixel());
    t.checkExpect(iter.thisIter1(curPixel), new ColIterator(curPixel));
  }
  
  //new test
  public void testPrevSeamContainer(Tester t) {
    this.init();
    PrevSeamContainer prevCon = new PrevSeamContainer(this.deque7.topLeft.seamInfo(), true);
    t.checkExpect(prevCon.seam, this.deque7.topLeft.seamInfo());
    t.checkExpect(prevCon.isVertical(), true);
  }
  
  //new test
  public void testRenderEnergy(Tester t) {
    this.init();
    WorldScene image = this.deque7.renderImageEnergy();
    
    t.checkExpect(image.width, this.deque7.getWidth());
    t.checkExpect(image.height, this.deque7.getHeight());
  }
  
  //new test
  public void testRenderTotalWeight(Tester t) {
    this.init();
    WorldScene image = this.deque7.renderImageTotalWeight();
    
    t.checkExpect(image.width, this.deque7.getWidth());
    t.checkExpect(image.height, this.deque7.getHeight());
  }
  
  //new test
  public void testMaxTotalWeight(Tester t) {
    this.init();
    t.checkInexact(this.deque7.maxTotalWeight(), 4.24, 0.1);
  }
}