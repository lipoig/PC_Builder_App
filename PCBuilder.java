import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.*;

/**
 * PCBuilder.java
 * Single-file console application that:
 * - Loads components from components.xml
 * - Lets user pick a motherboard
 * - Filters CPUs (socket) and RAM (type) based on motherboard
 * - Lets user pick GPU and PSU (all shown)
 * - Displays final PC build
 *
 * Compile:
 *   javac -cp . PCBuilder.java
 *
 * Run:
 *   java -cp . PCBuilder
 */
public class PCBuilder {

    // Component classes
    static class Motherboard {
        String name, manufacturer, socket, ramType;
        Motherboard(String name, String manufacturer, String socket, String ramType) {
            this.name = name;
            this.manufacturer = manufacturer;
            this.socket = socket;
            this.ramType = ramType;
        }
        public String toString() {
            return String.format("%s by %s (Socket: %s, RAM: %s)", name, manufacturer, socket, ramType);
        }
    }

    static class CPU {
        String name, manufacturer, socket;
        int cores;
        CPU(String name, String manufacturer, String socket, int cores) {
            this.name = name; this.manufacturer = manufacturer; this.socket = socket; this.cores = cores;
        }
        public String toString() {
            return String.format("%s by %s (Socket: %s, Cores: %d)", name, manufacturer, socket, cores);
        }
    }

    static class RAM {
        String name, manufacturer, type;
        int sizeGB;
        RAM(String name, String manufacturer, String type, int sizeGB) {
            this.name = name; this.manufacturer = manufacturer; this.type = type; this.sizeGB = sizeGB;
        }
        public String toString() {
            return String.format("%s by %s (%dGB, %s)", name, manufacturer, sizeGB, type);
        }
    }

    static class GPU {
        String name, manufacturer;
        int memoryGB;
        GPU(String name, String manufacturer, int memoryGB) {
            this.name = name; this.manufacturer = manufacturer; this.memoryGB = memoryGB;
        }
        public String toString() {
            return String.format("%s by %s (%dGB)", name, manufacturer, memoryGB);
        }
    }

    static class PSU {
        String name, manufacturer;
        int watt;
        boolean modular;
        PSU(String name, String manufacturer, int watt, boolean modular) {
            this.name = name; this.manufacturer = manufacturer; this.watt = watt; this.modular = modular;
        }
        public String toString() {
            return String.format("%s by %s (%dW, %s)", name, manufacturer, watt, modular ? "Modular" : "Non-modular");
        }
    }

    // Final build
    static class PCBuild {
        Motherboard mb;
        CPU cpu;
        RAM ram;
        GPU gpu;
        PSU psu;
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("=== Final PC Build ===\n");
            sb.append("Motherboard: ").append(mb).append("\n");
            sb.append("CPU:         ").append(cpu).append("\n");
            sb.append("RAM:         ").append(ram).append("\n");
            sb.append("GPU:         ").append(gpu).append("\n");
            sb.append("PSU:         ").append(psu).append("\n");
            return sb.toString();
        }
    }

    // Data containers
    static List<Motherboard> motherboards = new ArrayList<>();
    static List<CPU> cpus = new ArrayList<>();
    static List<RAM> rams = new ArrayList<>();
    static List<GPU> gpus = new ArrayList<>();
    static List<PSU> psus = new ArrayList<>();

    // Main
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Load data
        boolean loaded = loadData("components.xml");
        if (!loaded) {
            System.out.println("Failed to load components.xml. Make sure the file exists in the working directory.");
            scanner.close();
            return;
        }

        System.out.println("Welcome to the Console PC Builder!\n");

        while (true) {
            // 2. Select motherboard
            System.out.println("Available motherboards:");
            int mbIndex = selectFromList(scanner, motherboards);
            Motherboard chosenMB = motherboards.get(mbIndex);

            // 3. Filter compatible CPUs and RAMs
            List<CPU> compatibleCPUs = filterCPUsBySocket(chosenMB.socket);
            List<RAM> compatibleRAMs = filterRAMsByType(chosenMB.ramType);

            if (compatibleCPUs.isEmpty()) {
                System.out.println("\nNo compatible CPUs found for this motherboard. Please select a different motherboard.\n");
                continue; // let user pick a different motherboard
            }
            if (compatibleRAMs.isEmpty()) {
                System.out.println("\nNo compatible RAM found for this motherboard. Please select a different motherboard.\n");
                continue;
            }

            // 4. Select CPU
            System.out.println("\nCompatible CPUs:");
            int cpuIndex = selectFromList(scanner, compatibleCPUs);
            CPU chosenCPU = compatibleCPUs.get(cpuIndex);

            // 5. Select RAM
            System.out.println("\nCompatible RAM modules:");
            int ramIndex = selectFromList(scanner, compatibleRAMs);
            RAM chosenRAM = compatibleRAMs.get(ramIndex);

            // 6. Select GPU (all)
            System.out.println("\nAvailable GPUs:");
            int gpuIndex = selectFromList(scanner, gpus);
            GPU chosenGPU = gpus.get(gpuIndex);

            // 7. Select PSU (all)
            System.out.println("\nAvailable PSUs:");
            int psuIndex = selectFromList(scanner, psus);
            PSU chosenPSU = psus.get(psuIndex);

            // 8. Show final build
            PCBuild build = new PCBuild();
            build.mb = chosenMB;
            build.cpu = chosenCPU;
            build.ram = chosenRAM;
            build.gpu = chosenGPU;
            build.psu = chosenPSU;

            System.out.println("\n" + build);

            // Ask if user wants to build another
            System.out.print("Build another PC? (y/n): ");
            String again = scanner.nextLine().trim().toLowerCase();
            if (!again.equals("y") && !again.equals("yes")) {
                System.out.println("Thank you for using Console PC Builder. Goodbye!");
                break;
            }
            System.out.println();
        }

        scanner.close();
    }

    // Generic method to display list and let user select (validates input)
    private static <T> int selectFromList(Scanner scanner, List<T> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("[%d] %s%n", i + 1, list.get(i).toString());
        }
        int choice = -1;
        while (true) {
            System.out.print("Enter the number of your choice: ");
            String line = scanner.nextLine().trim();
            try {
                choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= list.size()) {
                    return choice - 1;
                } else {
                    System.out.printf("Please enter a number between 1 and %d.%n", list.size());
                }
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input — enter a numeric choice.");
            }
        }
    }

    // Filtering helpers
    private static List<CPU> filterCPUsBySocket(String socket) {
        List<CPU> out = new ArrayList<>();
        for (CPU c : cpus) {
            if (c.socket.equalsIgnoreCase(socket)) out.add(c);
        }
        return out;
    }

    private static List<RAM> filterRAMsByType(String type) {
        List<RAM> out = new ArrayList<>();
        for (RAM r : rams) {
            if (r.type.equalsIgnoreCase(type)) out.add(r);
        }
        return out;
    }

    // Load components from XML file (components.xml)
    private static boolean loadData(String xmlPath) {
        try {
            File f = new File(xmlPath);
            if (!f.exists()) {
                System.err.println("XML file not found: " + xmlPath);
                return false;
            }

            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(f);
            doc.getDocumentElement().normalize();

            // Motherboards
            NodeList mbNodes = doc.getElementsByTagName("motherboard");
            for (int i = 0; i < mbNodes.getLength(); i++) {
                Node node = mbNodes.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element e = (Element) node;
                    String name = getTagValue(e, "name");
                    String manufacturer = getTagValue(e, "manufacturer");
                    String socket = getTagValue(e, "socket");
                    String ramType = getTagValue(e, "ramType");
                    motherboards.add(new Motherboard(name, manufacturer, socket, ramType));
                }
            }

            // CPUs
            NodeList cpuNodes = doc.getElementsByTagName("cpu");
            for (int i = 0; i < cpuNodes.getLength(); i++) {
                Node node = cpuNodes.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element e = (Element) node;
                    String name = getTagValue(e, "name");
                    String manufacturer = getTagValue(e, "manufacturer");
                    String socket = getTagValue(e, "socket");
                    int cores = parseIntSafe(getTagValue(e, "cores"), 0);
                    cpus.add(new CPU(name, manufacturer, socket, cores));
                }
            }

            // RAM
            NodeList ramNodes = doc.getElementsByTagName("ram");
            for (int i = 0; i < ramNodes.getLength(); i++) {
                Node node = ramNodes.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element e = (Element) node;
                    String name = getTagValue(e, "name");
                    String manufacturer = getTagValue(e, "manufacturer");
                    String type = getTagValue(e, "type");
                    int size = parseIntSafe(getTagValue(e, "sizeGB"), 0);
                    rams.add(new RAM(name, manufacturer, type, size));
                }
            }

            // GPU
            NodeList gpuNodes = doc.getElementsByTagName("gpu");
            for (int i = 0; i < gpuNodes.getLength(); i++) {
                Node node = gpuNodes.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element e = (Element) node;
                    String name = getTagValue(e, "name");
                    String manufacturer = getTagValue(e, "manufacturer");
                    int mem = parseIntSafe(getTagValue(e, "memoryGB"), 0);
                    gpus.add(new GPU(name, manufacturer, mem));
                }
            }

            // PSU
            NodeList psuNodes = doc.getElementsByTagName("psu");
            for (int i = 0; i < psuNodes.getLength(); i++) {
                Node node = psuNodes.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element e = (Element) node;
                    String name = getTagValue(e, "name");
                    String manufacturer = getTagValue(e, "manufacturer");
                    int watt = parseIntSafe(getTagValue(e, "watt"), 0);
                    boolean modular = Boolean.parseBoolean(getTagValue(e, "modular"));
                    psus.add(new PSU(name, manufacturer, watt, modular));
                }
            }

            // Basic validation
            if (motherboards.isEmpty() || cpus.isEmpty() || rams.isEmpty() || gpus.isEmpty() || psus.isEmpty()) {
                System.err.println("Warning: One or more component categories are empty after parsing.");
            }

            return true;

        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // Helper: get text value of child tag
    private static String getTagValue(Element parent, String tagName) {
        NodeList nl = parent.getElementsByTagName(tagName);
        if (nl.getLength() == 0) return "";
        Node n = nl.item(0);
        if (n == null) return "";
        String txt = n.getTextContent();
        return txt == null ? "" : txt.trim();
    }

    private static int parseIntSafe(String s, int fallback) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return fallback;
        }
    }
}
