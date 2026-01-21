========================================
        ONLINE ART GALLERY SYSTEM
========================================

Author      : Mahad Rafiq
Language    : Java
Concepts    : OOP, Interfaces, Abstract Classes, Swing GUI, File Handling
Application : Desktop (Java Swing)

----------------------------------------
PROJECT DESCRIPTION
----------------------------------------
The Online Art Gallery System is a Java-based desktop application developed
using Object-Oriented Programming principles. It allows management of:

1. Artists
2. Artworks
3. Exhibitions

The system provides a graphical user interface (GUI) using Java Swing and
stores data permanently using text files (File Handling).

----------------------------------------
OOP CONCEPTS USED
----------------------------------------
1. Interface
   - Manageable interface defines common operations:
     add(), view(), update(), delete()

2. Abstract Class
   - Person is an abstract class containing common attributes:
     id and name

3. Inheritance
   - Artist class extends Person

4. Polymorphism
   - Manageable reference used to handle Artist, Artwork, and Exhibition
     managers dynamically

5. Encapsulation
   - Data stored in objects and accessed through methods

----------------------------------------
SYSTEM FEATURES
----------------------------------------
ARTIST MANAGEMENT
- Add Artist
- View Artists
- Update Artist
- Delete Artist

ARTWORK MANAGEMENT
- Add Artwork
- View Artworks
- Update Artwork
- Delete Artwork

EXHIBITION MANAGEMENT
- Add Exhibition
- View Exhibitions
- Update Exhibition
- Delete Exhibition

----------------------------------------
FILE HANDLING
----------------------------------------
The application uses text files to store data permanently:

- artists.txt
- artworks.txt
- exhibitions.txt

Each manager class automatically:
- Loads data from file on startup
- Saves data to file after add/update/delete operations

----------------------------------------
HOW TO RUN THE PROGRAM
----------------------------------------
1. Make sure Java (JDK) is installed.
2. Save the file as:
   ArtGalleryApp.java
3. Compile the program:
   javac ArtGalleryApp.java
4. Run the program:
   java ArtGalleryApp
5. The GUI window will appear with three buttons:
   - Artist Management
   - Artwork Management
   - Exhibition Management

----------------------------------------
USER INTERFACE
----------------------------------------
- Java Swing GUI
- Buttons for each module
- Dialog boxes (JOptionPane) for:
  - Input
  - Displaying records
  - Error messages

----------------------------------------
KNOWN ISSUE / IMPORTANT NOTE
----------------------------------------
Currently, the `toFile()` methods save data in a multi-line
formatted style, while the `load()` methods expect comma-separated values.

To avoid data loading issues:
- Either modify `toFile()` to save comma-separated values
- OR update `load()` to read the formatted data correctly

----------------------------------------
FUTURE IMPROVEMENTS
----------------------------------------
- Improve file format consistency
- Add validation for duplicate IDs
- Add search functionality
- Improve GUI design with menus and tables
- Add exception handling messages

----------------------------------------
END OF FILE
----------------------------------------
