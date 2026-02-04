# Seam Carving Image Processor (Java)

## Overview
This project implements a seam carving–based image processor in Java. Seam carving is a content-aware image resizing technique that removes low-energy paths of pixels (seams) to reduce image dimensions while preserving important visual features.

The core of the implementation models an image as a graph of interconnected pixels, allowing efficient traversal and energy computation for seam selection and removal.

## Key Features
- Pixel graph representation with directional and diagonal adjacency
- Brightness and energy calculations based on neighboring pixels
- Horizontal and vertical energy computation
- Foundations for seam identification and removal
- Interactive visualization support via the JavaLib World framework

## Technologies Used
- **Java**
- **JavaLib World & WorldImages**
- **Object-oriented design**
- **Graph-based data structures**
- **Functional interfaces and iterators**

## Project Structure Notes
The structure and file organization of this repository reflect **specific academic assignment requirements** rather than typical production or library-style organization. In particular:
- Multiple responsibilities are intentionally colocated
- Certain abstractions and interfaces were mandated by the assignment spec
- Testing and visualization code follow course-provided frameworks

For a professional or production setting, this project would benefit from further modularization and package-level separation.

## Academic Context
This project was completed as part of a university-level computer science course focusing on:
- Object-oriented design
- Data structure modeling
- Image processing concepts
- Algorithmic reasoning

Despite the structural constraints, the implementation emphasizes correctness, clarity of logic, and adherence to design principles required by the assignment.

## Future Improvements
- Refactor into clearer packages (model / algorithm / visualization)
- Add support for loading external images
- Optimize seam selection performance
- Expand automated test coverage
- Provide a command-line or GUI interface independent of course libraries

---

*This repository is published for portfolio and educational purposes.*

