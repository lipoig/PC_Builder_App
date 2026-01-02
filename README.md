# Console PC Builder

A Java console application that guides users through building a custom PC by selecting compatible components. The program intelligently filters CPUs and RAM based on motherboard compatibility, ensuring all selected parts work together.

## Features

- 🖥️ **Smart Component Filtering**: Automatically filters CPUs and RAM based on motherboard socket and RAM type
- 📋 **XML-Based Component Library**: Easy-to-edit XML file for managing all PC components
- ✅ **Input Validation**: Prevents invalid selections and ensures compatibility
- 🔄 **Multiple Builds**: Build multiple PC configurations in one session
- 📊 **Build Summary**: Displays complete PC specifications after selection
- 🎯 **User-Friendly**: Simple numbered menu system for component selection

## Requirements

- **Java Development Kit (JDK)**: Version 8 or higher
- **Operating System**: Windows, macOS, or Linux
- **XML Parser**: Built-in Java XML DOM parser (included in JDK)

## Project Structure

```
pc-builder/
│
├── PCBuilder.java      # Main application file
├── components.xml      # Component database
└── README.md          # Documentation (this file)
```

## Installation

### Step 1: Verify Java Installation

Check if Java is installed:

```bash
java -version
```

If not installed, download from [Oracle Java](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/).

### Step 2: Download Files

Ensure both files are in the same directory:
- `PCBuilder.java` - The main program
- `components.xml` - Component database

### Step 3: Compile the Program

```bash
javac PCBuilder.java
```

This creates `PCBuilder.class` and several inner class files.

### Step 4: Run the Program

```bash
java PCBuilder
```

## Usage

### Starting the Application

1. Run the program using `java PCBuilder`
2. The application loads components from `components.xml`
3. If successful, you'll see: `Welcome to the Console PC Builder!`

### Building a PC

#### Step 1: Select Motherboard

```
Available motherboards:
[1] ASUS Prime B550-PLUS by ASUS (Socket: AM4, RAM: DDR4)
[2] MSI MPG Z690 Carbon by MSI (Socket: LGA1700, RAM: DDR5)
[3] Gigabyte B660M DS3H by Gigabyte (Socket: LGA1700, RAM: DDR4)
Enter the number of your choice: 1
```

#### Step 2: Select CPU

Only CPUs with matching socket are displayed:

```
Compatible CPUs:
[1] AMD Ryzen 5 5600X by AMD (Socket: AM4, Cores: 6)
Enter the number of your choice: 1
```

#### Step 3: Select RAM

Only RAM modules with matching type are displayed:

```
Compatible RAM modules:
[1] Corsair Vengeance LPX 16GB by Corsair (16GB, DDR4)
[2] G.Skill Ripjaws V 8GB by G.Skill (8GB, DDR4)
Enter the number of your choice: 1
```

#### Step 4: Select GPU

All GPUs are compatible:

```
Available GPUs:
[1] NVIDIA GeForce RTX 4070 by NVIDIA (12GB)
[2] AMD Radeon RX 7800 XT by AMD (16GB)
Enter the number of your choice: 1
```

#### Step 5: Select PSU

All PSUs are compatible:

```
Available PSUs:
[1] Corsair RM750x by Corsair (750W, Modular)
[2] Seasonic Focus GX-650 by Seasonic (650W, Modular)
Enter the number of your choice: 1
```

#### Step 6: View Build Summary

```
=== Final PC Build ===
Motherboard: ASUS Prime B550-PLUS by ASUS (Socket: AM4, RAM: DDR4)
CPU:         AMD Ryzen 5 5600X by AMD (Socket: AM4, Cores: 6)
RAM:         Corsair Vengeance LPX 16GB by Corsair (16GB, DDR4)
GPU:         NVIDIA GeForce RTX 4070 by NVIDIA (12GB)
PSU:         Corsair RM750x by Corsair (750W, Modular)

Build another PC? (y/n): n
Thank you for using Console PC Builder. Goodbye!
```

## XML File Structure

The `components.xml` file contains all component data:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<components>
  
  <motherboards>
    <motherboard>
      <name>ASUS Prime B550-PLUS</name>
      <manufacturer>ASUS</manufacturer>
      <socket>AM4</socket>
      <ramType>DDR4</ramType>
    </motherboard>
  </motherboards>

  <cpus>
    <cpu>
      <name>AMD Ryzen 5 5600X</name>
      <manufacturer>AMD</manufacturer>
      <socket>AM4</socket>
      <cores>6</cores>
    </cpu>
  </cpus>

  <rams>
    <ram>
      <name>Corsair Vengeance LPX 16GB</name>
      <manufacturer>Corsair</manufacturer>
      <type>DDR4</type>
      <sizeGB>16</sizeGB>
    </ram>
  </rams>

  <gpus>
    <gpu>
      <name>NVIDIA GeForce RTX 4070</name>
      <manufacturer>NVIDIA</manufacturer>
      <memoryGB>12</memoryGB>
    </gpu>
  </gpus>

  <psus>
    <psu>
      <name>Corsair RM750x</name>
      <manufacturer>Corsair</manufacturer>
      <watt>750</watt>
      <modular>true</modular>
    </psu>
  </psus>

</components>
```

## Adding New Components

### Adding a Motherboard

```xml
<motherboard>
  <name>Your Motherboard Name</name>
  <manufacturer>Manufacturer Name</manufacturer>
  <socket>AM5</socket>              <!-- CPU socket type -->
  <ramType>DDR5</ramType>            <!-- RAM type -->
</motherboard>
```

**Common Sockets**: AM4, AM5, LGA1700, LGA1200

### Adding a CPU

```xml
<cpu>
  <name>Your CPU Name</name>
  <manufacturer>AMD or Intel</manufacturer>
  <socket>AM5</socket>               <!-- Must match motherboard socket -->
  <cores>8</cores>                   <!-- Number of cores -->
</cpu>
```

### Adding RAM

```xml
<ram>
  <name>Your RAM Name</name>
  <manufacturer>Manufacturer Name</manufacturer>
  <type>DDR5</type>                  <!-- Must match motherboard RAM type -->
  <sizeGB>32</sizeGB>                <!-- Size in GB -->
</ram>
```

**Common RAM Types**: DDR4, DDR5

### Adding a GPU

```xml
<gpu>
  <name>Your GPU Name</name>
  <manufacturer>NVIDIA or AMD</manufacturer>
  <memoryGB>16</memoryGB>            <!-- VRAM in GB -->
</gpu>
```

### Adding a PSU

```xml
<psu>
  <name>Your PSU Name</name>
  <manufacturer>Manufacturer Name</manufacturer>
  <watt>850</watt>                   <!-- Wattage -->
  <modular>true</modular>            <!-- true or false -->
</psu>
```

## Compatibility Logic

### CPU Compatibility
- **Rule**: CPU socket must match motherboard socket
- **Example**: AM4 motherboard → only AM4 CPUs shown

### RAM Compatibility
- **Rule**: RAM type must match motherboard RAM type
- **Example**: DDR4 motherboard → only DDR4 RAM shown

### GPU Compatibility
- **Rule**: All GPUs are compatible (displayed to all users)

### PSU Compatibility
- **Rule**: All PSUs are compatible (displayed to all users)

## Input Validation

The program validates all user input:

- ✅ Only numeric input accepted
- ✅ Numbers must be within valid range
- ✅ Invalid input prompts user to try again
- ✅ Empty selections not allowed

**Example**:
```
Enter the number of your choice: abc
Invalid input – enter a numeric choice.
Enter the number of your choice: 10
Please enter a number between 1 and 3.
Enter the number of your choice: 2
```

## Technical Details

### Classes

1. **Motherboard**: Stores name, manufacturer, socket, RAM type
2. **CPU**: Stores name, manufacturer, socket, cores
3. **RAM**: Stores name, manufacturer, type, size (GB)
4. **GPU**: Stores name, manufacturer, memory (GB)
5. **PSU**: Stores name, manufacturer, wattage, modular status
6. **PCBuild**: Contains final selection of all components

### Methods

- `loadData()`: Parses XML and populates component lists
- `selectFromList()`: Generic selection method with validation
- `filterCPUsBySocket()`: Filters CPUs by socket compatibility
- `filterRAMsByType()`: Filters RAM by type compatibility
- `getTagValue()`: Helper to extract XML element values
- `parseIntSafe()`: Safe integer parsing with fallback

### Data Structures

- `ArrayList<Motherboard>` - All motherboards
- `ArrayList<CPU>` - All CPUs
- `ArrayList<RAM>` - All RAM modules
- `ArrayList<GPU>` - All GPUs
- `ArrayList<PSU>` - All PSUs

## Troubleshooting

### Issue: "Failed to load components.xml"

**Cause**: XML file not found in working directory

**Solution**: 
```bash
# Verify file exists
ls components.xml  # Linux/Mac
dir components.xml  # Windows

# Ensure you're running from correct directory
cd /path/to/project
java PCBuilder
```

### Issue: "No compatible CPUs found"

**Cause**: No CPUs match the selected motherboard socket

**Solution**: Add CPUs with matching socket to `components.xml` or select a different motherboard

### Issue: Compilation errors

**Cause**: Java version incompatibility

**Solution**:
```bash
# Check Java version (need 8+)
java -version
javac -version

# Compile with specific version
javac -source 8 -target 8 PCBuilder.java
```

### Issue: XML parsing error

**Cause**: Malformed XML syntax

**Solution**: Validate your XML file:
- Check all opening tags have closing tags
- Verify proper nesting
- Ensure no special characters without CDATA
- Use XML validator online

### Issue: "Warning: One or more component categories are empty"

**Cause**: XML file missing required elements

**Solution**: Ensure `components.xml` has at least one of each:
- `<motherboard>`
- `<cpu>`
- `<ram>`
- `<gpu>`
- `<psu>`

## Advanced Usage

### Running with Custom XML File

Modify the `loadData()` call in `main()`:

```java
boolean loaded = loadData("my_components.xml");
```

### Multiple Builds

The program supports building multiple PCs in one session:

```
Build another PC? (y/n): y
```

Enter `y` or `yes` to start a new build, anything else to exit.

### Recompiling After Changes

After modifying `PCBuilder.java`:

```bash
javac PCBuilder.java
java PCBuilder
```

After modifying `components.xml`, just restart the program.

## Example Build Scenarios

### Budget Gaming PC

```
Motherboard: Gigabyte B660M DS3H (LGA1700, DDR4)
CPU: Intel Core i5-12400 (6 cores)
RAM: G.Skill Ripjaws V 8GB (DDR4)
GPU: AMD Radeon RX 7800 XT (16GB)
PSU: Seasonic Focus GX-650 (650W)
```

### High-End Workstation

```
Motherboard: MSI MPG Z690 Carbon (LGA1700, DDR5)
CPU: Intel Core i7-12700K (12 cores)
RAM: Kingston Fury Beast 32GB (DDR5)
GPU: NVIDIA GeForce RTX 4070 (12GB)
PSU: Corsair RM750x (750W)
```

### AMD Gaming Build

```
Motherboard: ASUS Prime B550-PLUS (AM4, DDR4)
CPU: AMD Ryzen 5 5600X (6 cores)
RAM: Corsair Vengeance LPX 16GB (DDR4)
GPU: NVIDIA GeForce RTX 4070 (12GB)
PSU: Corsair RM750x (750W)
```

## Future Enhancements

Potential features for future versions:

- 💰 Component pricing and budget tracking
- ⚡ Power consumption calculation
- 🎨 GUI interface using JavaFX or Swing
- 💾 Save builds to file
- 📈 Performance benchmarking estimates
- 🔍 Search and filter components
- 🌐 Import components from online databases
- ✏️ Edit existing builds
- 📊 Compare multiple builds side-by-side

## Educational Value

This project demonstrates:

- ✅ Object-Oriented Programming (OOP)
- ✅ XML parsing with DOM
- ✅ Generic methods and type parameters
- ✅ Input validation and error handling
- ✅ ArrayList manipulation and filtering
- ✅ Console I/O with Scanner
- ✅ String formatting and display
- ✅ File handling in Java

## Contributing

To add more components:

1. Edit `components.xml`
2. Add new entries following the existing format
3. Ensure socket/RAM type compatibility
4. Save and restart the program

## License

This project is created for educational purposes.

## Support

If you encounter issues:

1. Check Java version: `java -version` (need 8+)
2. Verify `components.xml` is in working directory
3. Validate XML syntax using online tools
4. Review error messages for specific issues
5. Check file permissions (read access required)

---

**Version**: 1.0  
**Last Updated**: January 2026  
**Language**: Java 8+  
**Dependencies**: None (uses standard Java libraries)
