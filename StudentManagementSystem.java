import java.util.*;

class StudentManagementSystem {
    // Batch status
    public static final int ENROLLMENTOPEN = 1;
    public static final int ENROLLMENTCLOSED = 0;

    // Batch data
    public static int[] batchNameArray = { 105, 106, 107, 108, 109, 110 };
    public static int[] batchStatusArray = { 0, 0, 0, 0, 1, 1 };

    public static int batchNum;
    public static String nicid;
    public static String NAME;
    public static String newStudentId;
    public static Scanner input = new Scanner(System.in);
    public static boolean isAdded = false;

    public static void addToArrays() {
        String[] tempRegNo = new String[regNoArray.length + 1];
        String[] tempNic = new String[nicArray.length + 1];
        String[] tempName = new String[nameArray.length + 1];
        int[] tempPrf = new int[prfArray.length + 1];
        int[] tempDbms = new int[dbmsArray.length + 1];

        for (int i = 0; i < regNoArray.length; i++) {
            tempRegNo[i] = regNoArray[i];
            tempNic[i] = nicArray[i];
            tempName[i] = nameArray[i];
            tempPrf[i] = prfArray[i];
            tempDbms[i] = dbmsArray[i];
        }

        tempRegNo[tempRegNo.length - 1] = newStudentId;
        tempNic[tempNic.length - 1] = nicid;
        tempName[tempName.length - 1] = NAME;
        tempPrf[tempPrf.length - 1] = -2;
        tempDbms[tempDbms.length - 1] = -2;

        regNoArray = tempRegNo;
        nicArray = tempNic;
        nameArray = tempName;
        prfArray = tempPrf;
        dbmsArray = tempDbms;
    }

    public static void nic() {
        isAdded = false;
        while (true) {
            System.out.print("Enter Student NIC: ");
            String n = input.next();
            boolean or = false;
            for (int i = 0; i < nicArray.length; i++) {
                if (nicArray[i].equals(n)) {
                    or = true;
                    break;
                }
            }
            if (or == true) {
                System.out.println("\t\t\t\t This student is already added to the system.");
                System.out.println();
                System.out.print("Do you want to try again? (Y/N): ");
                char choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    clearConsole();
                    System.out.println("-----------------------------------------------------------------");
                    System.out.println("|\t\t\tAdd Student\t\t\t\t|");
                    System.out.println("-----------------------------------------------------------------\n");
                    System.out.println();
                    System.out.println("Enter Batch Number (Students should be added): " + batchNum);
                    System.out.println();
                    continue;
                } else {
                    isAdded = false;
                    break;
                }
            } else {
                nicid = n;
                isAdded = true;
                break;
            }
        }
    }

    public static void seach() {
        isAdded = false;
        while (true) {
            System.out.print("Enter Batch Number (Students should be added): ");
            int n = input.nextInt();
            boolean or = false;
            int foundIndex = -1;
            for (int i = 0; i < batchNameArray.length; i++) {
                if (batchNameArray[i] == n) {
                    foundIndex = i;
                    if (batchStatusArray[i] == 1) {
                        or = true;
                    }
                    break;
                }
            }
            if (or == false) {
                if (foundIndex == -1) {
                    System.out.println();
                    System.out.println("I haven't made that batch");
                } else {
                    System.out.println();
                    System.out.println("\t\t\t\t Students cannot be added to this batch because enrollment is closed.");
                }
                System.out.print("Do you want to try again? (Y/N): ");
                char choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    clearConsole();
                    System.out.println("-----------------------------------------------------------------");
                    System.out.println("|\t\t\tAdd Student\t\t\t\t|");
                    System.out.println("-----------------------------------------------------------------\n");
                    System.out.println();
                    continue;
                } else {
                    isAdded = false;
                    break;
                }
            } else {
                batchNum = n;
                isAdded = true;
                break;
            }
        }
    }

    public static void studentid() {
        String pr = "";
        while (true) {
            System.out.print("Enter Lecture Mood (1-PHYSICAL 0-ONLINE): ");
            String str = input.next();
            char option = str.charAt(0);
            switch (option) {
                case '1':
                    pr = "PR";
                    break;
                case '0':
                    pr = "OR";
                    break;
                default:
                    System.out.println();
                    System.out.println("wrong option");
                    System.out.print("Do you want to try again? (Y/N): ");
                    char choice = input.next().charAt(0);
                    if (choice == 'Y' || choice == 'y') {
                        clearConsole();
                        System.out.println("-----------------------------------------------------------------");
                        System.out.println("|\t\t\tAdd Student\t\t\t\t|");
                        System.out.println("-----------------------------------------------------------------\n");
                        System.out.println();
                        System.out.println("Enter Batch Number (Students should be added): " + batchNum);
                        System.out.println();
                        System.out.println("Enter Student NIC: " + nicid);
                        System.out.println();
                        System.out.println("Enter Student Name: " + NAME);
                        System.out.println();
                        continue;
                    } else {
                        return;
                    }
            }

            int bachcount = 0;
            for (int i = 0; i < regNoArray.length; i++) {
                if (regNoArray[i].startsWith("PR24" + batchNum) || regNoArray[i].startsWith("OR24" + batchNum)) {
                    bachcount++;
                }
            }

            int nextNum = bachcount + 1;
            String num = "";

            if (nextNum < 10) {
                num = "00" + nextNum;
            } else if (nextNum < 100) {
                num = "0" + nextNum;
            } else {
                num = "" + nextNum;
            }

            String stId = pr + "24" + batchNum + num;
            newStudentId = stId;

            System.out.println("\n\tStudent ID : " + stId+"\n");
            return;
        }
    }

    // Student data
    public static String[] regNoArray = {
            "PR24105001", "PR24105002", "PR24105003", "PR24105004", "PR24105005",
            "PR24105006", "PR24105007", "PR24105008", "PR24105009", "PR24105010",
            "OR24105011", "OR24105012", "OR24105013", "OR24105014", "OR24105015",
            "PR24105016", "PR24105017", "PR24105018", "OR24105019", "OR24105020",
            "PR24105021", "PR24105022", "OR24105023", "OR24105024", "PR24105025",
            "PR24106001", "PR24106002", "PR24106003", "PR24106004", "PR24106005",
            "PR24106006", "PR24106007", "PR24106008", "PR24106009", "PR24106010",
            "OR24106011", "OR24106012", "OR24106013", "OR24106014", "OR24106015",
            "PR24106016", "PR24106017", "PR24106018", "OR24106019", "OR24106020",
            "PR24106021", "PR24106022", "OR24106023", "OR24106024", "PR24106025",
            "PR24107001", "PR24107002", "PR24107003", "PR24107004", "PR24107005",
            "PR24107006", "PR24107007", "PR24107008", "PR24107009", "PR24107010",
            "OR24107011", "OR24107012", "OR24107013", "OR24107014", "OR24107015",
            "PR24107016", "PR24107017", "PR24107018", "OR24107019", "OR24107020",
            "PR24107021", "PR24107022", "OR24107023", "OR24107024", "PR24107025",
            "PR24108001", "PR24108002", "PR24108003", "PR24108004", "PR24108005",
            "PR24108006", "PR24108007", "PR24108008", "PR24108009", "PR24108010",
            "OR24108011", "OR24108012", "OR24108013", "OR24108014", "OR24108015",
            "PR24108016", "PR24108017", "PR24108018", "OR24108019", "OR24108020",
            "PR24108021", "PR24108022", "OR24108023", "OR24108024", "PR24108025",
            "PR24109001", "PR24109002", "PR24109003", "PR24109004", "PR24109005",
            "PR24109006", "PR24109007", "PR24109008", "PR24109009", "PR24109010",
            "OR24109011", "OR24109012", "OR24109013", "OR24109014", "OR24109015",
            "PR24109016", "PR24109017", "PR24109018", "OR24109019", "OR24109020",
            "PR24109021", "PR24109022", "OR24109023", "OR24109024", "PR24109025",
            "PR24110001", "PR24110002", "PR24110003", "PR24110004", "PR24110005",
            "PR24110006", "PR24110007", "PR24110008", "PR24110009", "PR24110010",
            "OR24110011", "OR24110012", "OR24110013", "OR24110014", "OR24110015",
            "PR24110016", "PR24110017", "PR24110018", "OR24110019", "OR24110020",
            "PR24110021", "PR24110022", "OR24110023", "OR24110024", "PR24110025"
    };

    public static String[] nicArray = {
            "199501012345", "199503153872", "199506202198", "199509102983", "199511258739",
            "199512303498", "199502183764", "199504223198", "199508153210", "199510293417",
            "199601102375", "199604182938", "199606243879", "199608142178", "199610312475",
            "199611173452", "199603293481", "199605083217", "199607232198", "199609192375",
            "199701212483", "199703132487", "199706253478", "199708083298", "199710243651",
            "199712152983", "199702182734", "199704293187", "199705142375", "199709083751",
            "199801032874", "199803232871", "199806193428", "199808013764", "199810242374",
            "199812302984", "199802152348", "199805213471", "199807172398", "199811283472",
            "199901122471", "199903052984", "199906213874", "199908093412", "199910273894",
            "199912153482", "199902202394", "199904163874", "199907293481", "199911083479",
            "200001112374", "200003143478", "200006293874", "200008103471", "200010252984",
            "200012043894", "200002193874", "200004212374", "200005183492", "200007153871",
            "200101232984", "200103083471", "200106273894", "200108123984", "200110043728",
            "200112213874", "200102253471", "200104103874", "200105293784", "200107202983",
            "200201013874", "200203253471", "200206143874", "200208083471", "200210293874",
            "200212183471", "200202103874", "200204123894", "200205283471", "200207153874",
            "200301093874", "200303283471", "200306153874", "200308123471", "200310083874",
            "200312243471", "200302273874", "200304203471", "200305123874", "200307213471",
            "200401153874", "200403123471", "200406293874", "200408083471", "200410213874",
            "200412153471", "200402203874", "200404273471", "200405143874", "200407183471",
            "200501023874", "200503193471", "200506153874", "200508213471", "200510083874",
            "200512293471", "200502123874", "200504153471", "200505283874", "200507173471",
            "200203456782", "200305678901", "199601234567", "199511223344", "200412345678",
            "200512345678", "199909876543", "199812346789", "200010203040", "200608789012",
            "200012345678", "199812345679", "199902345678", "199712345670", "200102345671",
            "200203456782", "200305678901", "199601234567", "199511223344", "200412345678",
            "200512345678", "199909876543", "199812346789", "200010203040", "200608789012",
            "200012345678", "199812345679", "199902345678", "199712345670", "200102345671",
            "200203456782", "200305678901", "199601234567", "199511223344", "200412345678",
            "200203456782", "200305678901", "199601234567", "199511223344", "200412345678"
    };

    public static String[] nameArray = {
            "Gunawardena Weerasinghe", "Senanayake Silva", "Silva Kumara", "Kumara Herath", "Rathnayake Herath",
            "Wijesinghe Bandara", "Rajapaksha Herath", "Senanayake Karunaratne", "Karunaratne Jayasinghe",
            "Gunawardena Silva",
            "Weerasinghe Rajapaksha", "Silva Rathnayake", "Fernando Perera", "Kumara Abeysekera",
            "Ekanayake Rathnayake",
            "Herath Gunawardena", "Abeysekera Silva", "Weerasinghe Silva", "Jayasinghe Dias", "Bandara Rathnayake",
            "Silva Perera", "De Silva Dias", "Abeysekera Jayasinghe", "Rajapaksha Senanayake", "Kumara Karunaratne",
            "Silva Abeysekera", "Jayasinghe Bandara", "Rathnayake Kumara", "Weerasinghe Rajapaksha",
            "Senanayake Herath",
            "Perera Ekanayake", "Herath Jayasinghe", "Kumara Gunawardena", "Abeysekera Silva", "Dias Fernando",
            "Karunaratne Weerasinghe", "Ekanayake Bandara", "Rajapaksha Kumara", "Silva De Silva",
            "Gunawardena Rathnayake",
            "Bandara Karunaratne", "Fernando Perera", "De Silva Silva", "Rajapaksha Gunawardena", "Herath Weerasinghe",
            "Karunaratne Dias", "Jayasinghe Silva", "Senanayake Abeysekera", "Silva Jayasinghe", "Rathnayake Kumara",
            "Gunawardena Kumara", "Rajapaksha Silva", "Perera Jayasinghe", "Silva Ekanayake", "Dias Senanayake",
            "Herath Abeysekera", "Rathnayake Fernando", "Kumara Herath", "Weerasinghe Silva", "Senanayake Karunaratne",
            "Abeysekera Silva", "Bandara Gunawardena", "Karunaratne Weerasinghe", "Perera Herath", "Fernando Dias",
            "Weerasinghe Gunawardena", "Rathnayake Kumara", "Senanayake Fernando", "Silva Bandara", "Herath Rajapaksha",
            "Kumara Jayasinghe", "Abeysekera Perera", "Rathnayake Jayasinghe", "Kumara Weerasinghe",
            "Rajapaksha Ekanayake",
            "Fernando Rajapaksha", "Silva Gunawardena", "Perera Wijesinghe", "Herath Abeysekera",
            "Rajapaksha Ekanayake",
            "Karunaratne Silva", "Weerasinghe Fernando", "Silva Bandara", "Abeysekera Weerasinghe",
            "Kumara Karunaratne",
            "Dias Rajapaksha", "Herath Perera", "Rathnayake Gunawardena", "Ekanayake Jayasinghe", "Gunawardena Silva",
            "Rajapaksha Perera", "Karunaratne Jayasinghe", "Weerasinghe Abeysekera", "Rathnayake Fernando",
            "Kumara Herath",
            "Silva Weerasinghe", "Herath Karunaratne", "Abeysekera Silva", "Gunawardena Ekanayake",
            "Weerasinghe Kumara",
            "Weerasinghe Kumara", "Rajapaksha Abeysekera", "Gunawardena Perera", "Karunaratne Silva",
            "Herath Wijesinghe",
            "Rathnayake Ekanayake", "Silva Fernando", "Abeysekera Rajapaksha", "Fernando Bandara", "Perera Herath",
            "Weerasinghe Jayasinghe", "Silva Karunaratne", "Rathnayake Gunawardena", "Herath Kumara",
            "Abeysekera Silva",
            "Ekanayake Bandara", "Rajapaksha Fernando", "Gunawardena Weerasinghe", "Kumara Karunaratne", "Silva Dias",
            "Perera Weerasinghe", "Karunaratne Rajapaksha", "Jayasinghe Silva", "Rathnayake Perera", "Silva Ekanayake",
            "Silva Karunaratne", "Herath Fernando", "Kumara Jayasinghe", "Weerasinghe Perera", "Abeysekera Rajapaksha",
            "Rathnayake Karunaratne", "Ekanayake Bandara", "Gunawardena Perera", "Silva Wijesinghe",
            "Rajapaksha Jayasinghe",
            "Rathnayake Fernando", "Karunaratne Kumara", "Perera Silva", "Gunawardena Ekanayake", "Bandara Rajapaksha",
            "Silva Herath", "Rathnayake Weerasinghe", "Perera Gunawardena", "Herath Karunaratne", "Silva Rajapaksha",
            "Ekanayake Kumara", "Bandara Herath", "Weerasinghe Rajapaksha", "Karunaratne Abeysekera", "Perera Dias"
    };

    public static int[] prfArray = {
            85, 39, -1, 72, 44,
            91, 60, 38, 95, 49,
            -1, 67, 23, 58, 88,
            81, 73, 29, 62, -1,
            79, 53, 94, 47, 35,
            93, 15, -1, 82, 45,
            88, 23, 79, 37, -1,
            68, 100, 59, 29, 92,
            12, 77, 38, 66, 9,
            84, 51, 32, -1, 97,
            95, -1, 63, 88, 32,
            76, 97, 54, -1, 23,
            90, 35, 81, 61, 44,
            67, 100, 17, 85, 29,
            70, 42, -1, 60, 86,
            86, 57, 91, 35, -1,
            76, 48, 94, 23, 69,
            -1, 80, 55, 88, 32,
            100, 67, 43, -1, 90,
            60, 77, 25, 71, 84,
            92, 68, 59, 85, 63,
            76, 91, 70, 84, 63,
            72, 89, 45, 81, 77,
            68, 63, 88, 75, 90,
            57, 79, 92, 62, 100,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2
    };

    public static int[] dbmsArray = {
            66, 45, 93, 58, -1,
            37, 88, 21, 79, 40,
            76, 54, -1, 69, 92,
            25, 84, 33, 60, 71,
            59, -1, 98, 27, 48,
            35, 91, 60, -1, 72,
            49, 26, 80, 14, 89,
            67, -1, 31, 94, 53,
            78, 5, 90, 24, 86,
            39, -1, 61, 73, 100,
            38, 91, -1, 74, 55,
            82, 66, 49, 99, 13,
            80, 70, 93, 36, 59,
            85, 47, 90, -1, 22,
            77, 34, 63, 100, 29,
            79, 62, 87, -1, 54,
            46, 99, 39, 70, -1,
            75, 83, 58, 92, 30,
            91, 40, 63, 95, 68,
            -1, 66, 21, 88, 37,
            67, 91, 85, 73, 70,
            63, 76, 88, 55, 64,
            79, 80, 59, 92, 68,
            100, 77, 83, 45, 62,
            66, 59, 78, 85, 56,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2,
            -2, -2, -2, -2, -2
    };

    // console clear
    public final static void clearConsole() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            e.printStackTrace();
        }
    }

    // Exit
    public static void exit() {
        clearConsole();
        System.out.println("\n\t\tYou left the program...\n");
        System.exit(0);
    }

    // home page
    public static void homePage() {
        System.out.println("-----------------------------------------------------------------");
        System.out.println("|\t\t\tiCET Student Management System\t\t|");
        System.out.println("-----------------------------------------------------------------\n");
        System.out.println("[1] Student Management");
        System.out.println("\n[2] Batch Management ");
        System.out.println("\n[3] Grade Management");
        System.out.println("\n[4] Report Generator");
        System.out.println("\n[5] Exit");

        do {
            System.out.print("\n\nEnter an option to continue > ");
            int option = input.nextInt();

            switch (option) {
                case 1:
                    clearConsole();
                    studentManagement();
                    break;
                case 2:
                    clearConsole();
                    batchManagement();
                    break;
                case 3:
                    clearConsole();
                    gradeManagement();
                    break;
                case 4:
                    clearConsole();
                    reportGenerator();
                    break;
                case 5:
                    exit();
                    break;
                default:
                    System.out.println("Wrong option...");
            }
        } while (true);
    }

    // Student Management
    public static void studentManagement() {
        System.out.println("-----------------------------------------------------------------");
        System.out.println("|\t\t\tStudent Management\t\t\t|");
        System.out.println("-----------------------------------------------------------------\n");
        System.out.println("[1] Add Student");
        System.out.println("\n[2] Update Student ");
        System.out.println("\n[3] View Student Profile");
        System.out.println("\n[4] Delete Student Profile");
        System.out.println("\n[5] Exit");

        do {
            System.out.print("\n\nEnter an option to continue > ");
            int option = input.nextInt();

            switch (option) {
                case 1:
                    clearConsole();
                    addStudent();
                    break;
                case 2:
                    clearConsole();
                    updateStudent();
                    break;
                case 3:
                    clearConsole();
                    viewStudentProfile();
                    break;
                case 4:
                    clearConsole();
                    deleteStudentProfile();
                    break;
                case 5:
					clearConsole();
                    homePage();
                    break;
                default:
                    System.out.println("Wrong option...");
            }
        } while (true);
    }

    // Add Student
    public static void addStudent() {
        while (true) {
            clearConsole();
            System.out.println("-----------------------------------------------------------------");
            System.out.println("|\t\t\tAdd Student\t\t\t\t|");
            System.out.println("-----------------------------------------------------------------\n");
            System.out.println();

            seach();
            if (!isAdded) {
                clearConsole();
                studentManagement();
                return;
            }

            System.out.println();
            nic();
            if (!isAdded) {
                clearConsole();
                studentManagement();
                return;
            }

            System.out.println();
            System.out.print("Enter Student Name: ");
            input.nextLine();
            String name = input.nextLine();
            NAME = name;

            System.out.println();
            studentid();
            addToArrays();
            System.out.println("Student was successfully added to the system.");
            System.out.println();
            System.out.print("\nDo you want to add another student? (Y/N): ");
            char choice = input.next().charAt(0);
            if (choice != 'Y' && choice != 'y') {
                clearConsole();
                studentManagement();
                return;
            }
        }
    }

    // Update Student
    public static void updateStudent() {
        while (true) {
            clearConsole();
            System.out.println("-----------------------------------------------------------------");
            System.out.println("|\t\t\tUpdate Student\t\t\t\t|");
            System.out.println("-----------------------------------------------------------------\n");
            System.out.println();

            System.out.print("Enter Student Registration No: ");
            String regNo = input.next();

            int index = -1;
            for (int i = 0; i < regNoArray.length; i++) {
                if (regNoArray[i].equals(regNo)) {
                    index = i;
                    break;
                }
            }

            if (index == -1) {
                System.out.println("\n\t\t\t\t Invalid Student Registration No.");
                System.out.print("\nDo you want to try again? (Y/N): ");
                char choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    continue;
                } else {
                    clearConsole();
                    studentManagement();
                    return;
                }
            } else {
                System.out.println("\nStudent Name : " + nameArray[index]);
                System.out.println("Student NIC  : " + nicArray[index]);
                System.out.println();

                System.out.println("[1] Update Student Name");
                System.out.println("[2] Update Student NIC");
                System.out.print("\nEnter an option to continue > ");
                int option = input.nextInt();

                if (option == 1) {
                    System.out.print("\nEnter New Student Name: ");
                    input.nextLine();
                    String newName = input.nextLine();
                    nameArray[index] = newName;
                    System.out.println("\nStudent name updated successfully.");
                } else if (option == 2) {
                    System.out.print("\nEnter New Student NIC: ");
                    String newNic = input.next();

                    boolean duplicate = false;
                    for (int i = 0; i < nicArray.length; i++) {
                        if (nicArray[i].equals(newNic) && i != index) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("\n\t\t\t This NIC is already added to the system.");
                    } else {
                        nicArray[index] = newNic;
                        System.out.println("\nStudent NIC updated successfully.");
                    }
                } else {
                    System.out.println("\nWrong option...");
                }

                System.out.print("\nDo you want to update another student? (Y/N): ");
                char choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    continue;
                } else {
                    clearConsole();
                    studentManagement();
                    return;
                }
            }
        }
    }

    // View Student Profile
    public static void viewStudentProfile() {
        while (true) {
            clearConsole();
            System.out.println("-----------------------------------------------------------------");
            System.out.println("|\t\t\tView Student Profile\t\t\t|");
            System.out.println("-----------------------------------------------------------------\n");
            System.out.print("Enter Student Registration No: ");
            String tempno = input.next();

            int index = -1;
            for (int i = 0; i < regNoArray.length; i++) {
                if (regNoArray[i].equals(tempno)) {
                    index = i;
                    break;
                }
            }

            if (index == -1) {
                System.out.println("\n\t\t\t\t This student does not exist in the system.");
                System.out.print("\nDo you want to search another student details (Y/N): ");
                char choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    continue;
                } else {
                    clearConsole();
                    studentManagement();
                    return;
                }
            } else {
                int prf = prfArray[index];
                int dbms = dbmsArray[index];

                double prfGpa = 0;
                if (prf >= 90) {
                    prfGpa = 4.25;
                } else if (prf >= 80) {
                    prfGpa = 4.00;
                } else if (prf >= 75) {
                    prfGpa = 3.70;
                } else if (prf >= 70) {
                    prfGpa = 3.30;
                } else if (prf >= 65) {
                    prfGpa = 3.00;
                } else if (prf >= 60) {
                    prfGpa = 2.70;
                } else if (prf >= 55) {
                    prfGpa = 2.30;
                } else if (prf >= 50) {
                    prfGpa = 2.00;
                } else if (prf >= 45) {
                    prfGpa = 1.70;
                } else if (prf >= 40) {
                    prfGpa = 1.30;
                } else if (prf >= 30) {
                    prfGpa = 1.00;
                } else if (prf >= 20) {
                    prfGpa = 0.70;
                } else {
                    prfGpa = 0.00;
                }

                double dbmsGpa = 0;
                if (dbms >= 90) {
                    dbmsGpa = 4.25;
                } else if (dbms >= 80) {
                    dbmsGpa = 4.00;
                } else if (dbms >= 75) {
                    dbmsGpa = 3.70;
                } else if (dbms >= 70) {
                    dbmsGpa = 3.30;
                } else if (dbms >= 65) {
                    dbmsGpa = 3.00;
                } else if (dbms >= 60) {
                    dbmsGpa = 2.70;
                } else if (dbms >= 55) {
                    dbmsGpa = 2.30;
                } else if (dbms >= 50) {
                    dbmsGpa = 2.00;
                } else if (dbms >= 45) {
                    dbmsGpa = 1.70;
                } else if (dbms >= 40) {
                    dbmsGpa = 1.30;
                } else if (dbms >= 30) {
                    dbmsGpa = 1.00;
                } else if (dbms >= 20) {
                    dbmsGpa = 0.70;
                } else {
                    dbmsGpa = 0.00;
                }

                System.out.println("\nRegistration No : " + regNoArray[index]);
                System.out.println("Name            : " + nameArray[index]);
                System.out.println("NIC             : " + nicArray[index]);

                if (prf == -1) {
                    System.out.println("PRF Marks       : Absent");
                } else if (prf == -2) {
                    System.out.println("PRF Marks       : Not Conducted Yet");
                } else {
                    System.out.println("PRF Marks       : " + prf);
                }

                if (dbms == -1) {
                    System.out.println("DBMS Marks      : Absent");
                } else if (dbms == -2) {
                    System.out.println("DBMS Marks      : Not Conducted Yet");
                } else {
                    System.out.println("DBMS Marks      : " + dbms);
                }

                if (prf < 0 || dbms < 0) {
                    System.out.println("Student GPA     : N/A");
                } else {
                    double gpa = (prfGpa + dbmsGpa) / 2;
                    System.out.println("Student GPA     : " + gpa);
                }

                System.out.print("\nDo you want to search another student details (Y/N): ");
                char choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    continue;
                } else {
                    clearConsole();
                    studentManagement();
                    return;
                }
            }
        }
    }

    // Delete Student Profile
    public static void deleteStudentProfile() {
        while (true) {
           clearConsole();
            System.out.println("-----------------------------------------------------------------");
            System.out.println("|\t\t\tDelete Student Profile\t\t\t|");
            System.out.println("-----------------------------------------------------------------\n");
            System.out.print("Enter Student Registration No: ");
            String tempno = input.next();

            int index = -1;
            for (int i = 0; i < regNoArray.length; i++) {
                if (regNoArray[i].equals(tempno)) {
                    index = i;
                    break;
                }
            }

            if (index == -1) {
                System.out.println("\n\t\t\t\t This student does not exist in the system.");
                System.out.print("\nDo you want to delete another student profile (Y/N): ");
                char choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    continue;
                } else {
                    clearConsole();
                    studentManagement();
                    return;
                }
            } else {
                System.out.println("\nStudent Name : " + nameArray[index]);
                System.out.println("Student NIC  : " + nicArray[index]);

                System.out.print("\nAre you sure you want to delete this student (Y/N): ");
                char confirm = input.next().charAt(0);

                if (confirm == 'Y' || confirm == 'y') {
                    String[] tempRegNo = new String[regNoArray.length - 1];
                    String[] tempNic = new String[nicArray.length - 1];
                    String[] tempName = new String[nameArray.length - 1];
                    int[] tempPrf = new int[prfArray.length - 1];
                    int[] tempDbms = new int[dbmsArray.length - 1];

                    int j = 0;
                    for (int i = 0; i < regNoArray.length; i++) {
                        if (i == index) {
                            continue;
                        }
                        tempRegNo[j] = regNoArray[i];
                        tempNic[j] = nicArray[i];
                        tempName[j] = nameArray[i];
                        tempPrf[j] = prfArray[i];
                        tempDbms[j] = dbmsArray[i];
                        j++;
                    }

                    regNoArray = tempRegNo;
                    nicArray = tempNic;
                    nameArray = tempName;
                    prfArray = tempPrf;
                    dbmsArray = tempDbms;

                    System.out.println("\nStudent profile deleted successfully.");
                } else {
                    System.out.println("\nDelete cancelled.");
                }

                System.out.print("\nDo you want to delete another student profile (Y/N): ");
                char choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    continue;
                } else {
                    clearConsole();
                    studentManagement();
                    return;
                }
            }
        }
    }

    // Batch Management
    public static void batchManagement() {
        System.out.println("-----------------------------------------------------------------");
        System.out.println("|\t\t\tBatch Management \t\t\t|");
        System.out.println("-----------------------------------------------------------------\n");
        System.out.println("[1] Add Batch");
        System.out.println("\n[2] Update Batch");
        System.out.println("\n[3] View Batches");
        System.out.println("\n[4] Exit");
      
        do {
            System.out.print("\n\nEnter an option to continue > ");
            int option = input.nextInt();

            switch (option) {
                case 1:
                    clearConsole();
                    addbatch();
                    break;
                case 2:
                    clearConsole();
                    updatebatch();
                    break;
                case 3:
                    clearConsole();
                    viewbatche();
                    break;
                case 4:
                clearConsole();
                    homePage();
                    break;
                default:
                    System.out.println("Wrong option...");
            }
        } while (true);
    }

	//add batch
	public static void  addbatch() {
		while (true) {
            clearConsole();
            System.out.println("-----------------------------------------------------------------");
            System.out.println("|\t\t\tAdd Batch\t\t\t\t|");
            System.out.println("-----------------------------------------------------------------\n");
            System.out.print("Enter Batch Number: ");
            int tempno = input.nextInt();

            boolean isexist = false;
            for (int i = 0; i < batchNameArray.length; i++) {
                if (batchNameArray[i] == tempno) {
                    isexist = true;
                    break;
                }
            }

            char choice;

            if (isexist) {
                System.out.println("\nBatch is already added to the system.\n");
                System.out.print("Do you want to add another batch to the system (Y/N): ");
                choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    continue;
                } else {
                    clearConsole();
                    batchManagement();
                    return;
                }
            } else {
                int[] tempBatchNameArray = new int[batchNameArray.length + 1];
                int[] tempBatchStatusArray = new int[batchStatusArray.length + 1];

                for (int i = 0; i < batchNameArray.length; i++) {
                    tempBatchNameArray[i] = batchNameArray[i];
                    tempBatchStatusArray[i] = batchStatusArray[i];
                }

                tempBatchNameArray[tempBatchNameArray.length - 1] = tempno;
                tempBatchStatusArray[tempBatchStatusArray.length - 1] = ENROLLMENTOPEN;

                batchNameArray = tempBatchNameArray;
                batchStatusArray = tempBatchStatusArray;

                System.out.println("\nBatch was successfully added to the system.\n");
                System.out.print("Do you want to add another batch to the system (Y/N): ");
                choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    continue;
                } else {
                    clearConsole();
                    batchManagement();
                    return;
                }
            }
        }
	}
	
	//update batch
	public static void updatebatch() {
        while (true) {
            clearConsole();
            System.out.println("-----------------------------------------------------------------");
            System.out.println("|\t\t\tUpdate Batch\t\t\t\t|");
            System.out.println("-----------------------------------------------------------------\n");
            System.out.print("Enter Batch Number : ");
            int tempno = input.nextInt();

            int index = -1;
            for (int i = 0; i < batchNameArray.length; i++) {
                if (batchNameArray[i] == tempno) {
                    index = i;
                    break;
                }
            }

            char choice;

            if (index == -1) {
                System.out.println("\nThis batch does not exist in the system.\n");
                System.out.print("Do you want to update another batch details (Y/N): ");
                choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    continue;
                } else {
                    clearConsole();
                    batchManagement();
                    return;
                }
            } else {
                if (batchStatusArray[index] == ENROLLMENTOPEN) {
                    System.out.println("Current Status : ENROLLMENT OPEN\n");
                    System.out.print("Do you want to change the batch status to ENROLLMENT CLOSED(Y/N) ? ");
                    choice = input.next().charAt(0);
                    if (choice == 'Y' || choice == 'y') {
                        batchStatusArray[index] = ENROLLMENTCLOSED;
                        System.out.println("\n\tBatch Status updated successfully...\n");
                    }
                } else {
                    System.out.println("Current Status : ENROLLMENT CLOSED\n");
                    System.out.print("Do you want to change the batch status to ENROLLMENT OPEN(Y/N) ? ");
                    choice = input.next().charAt(0);
                    if (choice == 'Y' || choice == 'y') {
                        batchStatusArray[index] = ENROLLMENTOPEN;
                        System.out.println("\n\tBatch Status updated successfully...\n");
                    }
                }

                System.out.print("Do you want to update another batch details (Y/N): ");
                choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    continue;
                } else {
                    clearConsole();
                    batchManagement();
                    return;
                }
            }
        }
    }
	//view batch
	public static void viewbatche() {
        clearConsole();
        System.out.println("-----------------------------------------------------------------");
        System.out.println("|\t\t\tView Batch\t\t\t\t|");
        System.out.println("-----------------------------------------------------------------\n");
        System.out.println("-----------------------------------------------------------------");
        System.out.println("No\tBatch No\tStudent Count\tStatus");
        System.out.println("-----------------------------------------------------------------");

        for (int i = 0; i < batchNameArray.length; i++) {
            int batchNo = batchNameArray[i];
            int studentCount = 0;

            for (int j = 0; j < regNoArray.length; j++) {
                if (regNoArray[j].startsWith("PR24" + batchNo) || regNoArray[j].startsWith("OR24" + batchNo)) {
                    studentCount++;
                }
            }

            String statusText = "";
            if (batchStatusArray[i] == ENROLLMENTOPEN) {
                statusText = "ENROLLMENT OPEN";
            } else {
                statusText = "ENROLLMENT CLOSED";
            }

            System.out.println((i + 1) + "\t" + batchNo + "\t\t" + studentCount + "\t\t" + statusText);
            System.out.println("-----------------------------------------------------------------");
        }

        System.out.print("\nDo you want to go to the home page (Y/N): ");
        char choice = input.next().charAt(0);
        if (choice == 'Y' || choice == 'y') {
            clearConsole();
            homePage();
            return;
        } else {
            clearConsole();
            batchManagement();
            return;
        }
    }
    // Grade Management
    public static void gradeManagement() {
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("|\t\t\t\tGrade Management\t\t\t|");
        System.out.println("-------------------------------------------------------------------------\n");
        System.out.println("[1] PRF Marks Update");
        System.out.println("\n[2] DBMS Marks Update ");
        System.out.println("\n[3] Exit");
       
        do {
            System.out.print("\n\nEnter an option to continue > ");
            int option = input.nextInt();

            switch (option) {
                case 1:
                    clearConsole();
                    PRFMarks();
                    break;
                case 2:
                    clearConsole();
                    DBMSMarks();
                    break;
                case 3:
                   exit();
                    break;
                default:
                    System.out.println("Wrong option...");
            }
        } while (true);
    }

	public static void PRFMarks() {
        while (true) {
            clearConsole();
            System.out.println("-----------------------------------------------------------------");
            System.out.println("|\t\t\tPRF Marks Update\t\t\t|");
            System.out.println("-----------------------------------------------------------------\n");
            System.out.println();

            System.out.print("Enter Student Registration No: ");
            String regNo = input.next();

            int index = -1;
            for (int i = 0; i < regNoArray.length; i++) {
                if (regNoArray[i].equals(regNo)) {
                    index = i;
                    break;
                }
            }

            if (index == -1) {
                System.out.println("\n\t\t\t\t Invalid Student Registration No.");
                System.out.print("\nDo you want to try again? (Y/N): ");
                char choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    continue;
                } else {
                    clearConsole();
                    homePage();
                    return;
                }
            } else {
                System.out.println("\nRegistration No : " + regNoArray[index]);
                System.out.println("Name            : " + nameArray[index]);
                System.out.println("NIC             : " + nicArray[index]);

                if (prfArray[index] == -1) {
                    System.out.println("Current PRF     : Absent");
                } else if (prfArray[index] == -2) {
                    System.out.println("Current PRF     : Not Conducted Yet");
                } else {
                    System.out.println("Current PRF     : " + prfArray[index]);
                }

                while (true) {
                    System.out.print("\nEnter New PRF Marks (-1 for Absent, 0-100): ");
                    int newMarks = input.nextInt();

                    if (newMarks == -1 || (newMarks >= 0 && newMarks <= 100)) {
                        prfArray[index] = newMarks;
                        System.out.println("\nPRF marks updated successfully.");
                        break;
                    } else {
                        System.out.println("\nInvalid marks! Please enter -1 or a value between 0 and 100.");
                    }
                }

                System.out.print("\nDo you want to update another student's PRF marks? (Y/N): ");
                char choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    continue;
                } else {
                    clearConsole();
                    homePage();
                    return;
                }
            }
        }
    }
	public static void DBMSMarks() {
        while (true) {
            clearConsole();
            System.out.println("-----------------------------------------------------------------");
            System.out.println("|\t\t\tDBMS Marks Update\t\t\t|");
            System.out.println("-----------------------------------------------------------------\n");
            System.out.println();

            System.out.print("Enter Student Registration No: ");
            String regNo = input.next();

            int index = -1;
            for (int i = 0; i < regNoArray.length; i++) {
                if (regNoArray[i].equals(regNo)) {
                    index = i;
                    break;
                }
            }

            if (index == -1) {
                System.out.println("\n\t\t\t\t Invalid Student Registration No.");
                System.out.print("\nDo you want to try again? (Y/N): ");
                char choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    continue;
                } else {
                    clearConsole();
                    homePage();
                    return;
                }
            } else {
                System.out.println("\nRegistration No : " + regNoArray[index]);
                System.out.println("Name            : " + nameArray[index]);
                System.out.println("NIC             : " + nicArray[index]);

                if (dbmsArray[index] == -1) {
                    System.out.println("Current DBMS     : Absent");
                } else if (dbmsArray[index] == -2) {
                    System.out.println("Current DBMS     : Not Conducted Yet");
                } else {
                    System.out.println("Current DBMS     : " + dbmsArray[index]);
                }

                while (true) {
                    System.out.print("\nEnter New DBMS Marks (-1 for Absent, 0-100): ");
                    int newMarks = input.nextInt();

                    if (newMarks == -1 || (newMarks >= 0 && newMarks <= 100)) {
                        dbmsArray[index] = newMarks;
                        System.out.println("\nDBMS marks updated successfully.");
                        break;
                    } else {
                        System.out.println("\nInvalid marks! Please enter -1 or a value between 0 and 100.");
                    }
                }

                System.out.print("\nDo you want to update another student's DBMS marks? (Y/N): ");
                char choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    continue;
                } else {
                    clearConsole();
                    gradeManagement();
                    return;
                }
            }
        }
    }
    // Report Generator
    public static void reportGenerator() {
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("|\t\t\t\tReport  Generator\t\t\t|");
        System.out.println("-------------------------------------------------------------------------\n");
        System.out.println("[1] Student Registration Report");
        System.out.println("\n[2] Batch-wise Student Report ");
        System.out.println("\n[3] Industry Training Eligibility Report");
        System.out.println("\n[4] Exit");
        do {
            System.out.print("\n\nEnter an option to continue > ");
            int option = input.nextInt();

            switch (option) {
                case 1:
                    clearConsole();
                    studentRegistrationReport();
                    break;
                case 2:
                    clearConsole();
                    modulereports();
                    break;
                case 3:
                    clearConsole();
                    batchreport();
                    break;
                case 4:
					clearConsole();
                    homePage();
                    break;
                default:
                    System.out.println("Wrong option...");
            }
        } while (true);
    }


   public static void studentRegistrationReport() {
        clearConsole();
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        System.out.println("|\t\t\t\t\t\tStudent Registration Report\t\t\t\t\t\t|");
        System.out.println("-----------------------------------------------------------------------------------------------------------------\n");

        int n = regNoArray.length;

        String[] tempRegNo = new String[n];
        String[] tempName = new String[n];
        String[] tempNic = new String[n];
        int[] tempPrf = new int[n];
        int[] tempDbms = new int[n];

        for (int i = 0; i < n; i++) {
            tempRegNo[i] = regNoArray[i];
            tempName[i] = nameArray[i];
            tempNic[i] = nicArray[i];
            tempPrf[i] = prfArray[i];
            tempDbms[i] = dbmsArray[i];
        }

        
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (tempName[j].compareToIgnoreCase(tempName[j + 1]) > 0) {
                    String sTemp = tempName[j];
                    tempName[j] = tempName[j + 1];
                    tempName[j + 1] = sTemp;

                    String rTemp = tempRegNo[j];
                    tempRegNo[j] = tempRegNo[j + 1];
                    tempRegNo[j + 1] = rTemp;

                    String nTemp = tempNic[j];
                    tempNic[j] = tempNic[j + 1];
                    tempNic[j + 1] = nTemp;

                    int pTemp = tempPrf[j];
                    tempPrf[j] = tempPrf[j + 1];
                    tempPrf[j + 1] = pTemp;

                    int dTemp = tempDbms[j];
                    tempDbms[j] = tempDbms[j + 1];
                    tempDbms[j + 1] = dTemp;
                }
            }
        }

        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-5s %-18s %-30s %-16s %-12s %-12s %-8s%n", "No", "Registration No", "Student Name", "NIC", "PRF Marks", "DBMS Marks", "GPA");
        System.out.println("-----------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            int prf = tempPrf[i];
            int dbms = tempDbms[i];

            double prfGpa = 0.0;
            if (prf >= 90) {
                prfGpa = 4.25;
            } else if (prf >= 80) {
                prfGpa = 4.00;
            } else if (prf >= 75) {
                prfGpa = 3.70;
            } else if (prf >= 70) {
                prfGpa = 3.30;
            } else if (prf >= 65) {
                prfGpa = 3.00;
            } else if (prf >= 60) {
                prfGpa = 2.70;
            } else if (prf >= 55) {
                prfGpa = 2.30;
            } else if (prf >= 50) {
                prfGpa = 2.00;
            } else if (prf >= 45) {
                prfGpa = 1.70;
            } else if (prf >= 40) {
                prfGpa = 1.30;
            } else if (prf >= 30) {
                prfGpa = 1.00;
            } else if (prf >= 20) {
                prfGpa = 0.70;
            } else {
                prfGpa = 0.00;
            }

            double dbmsGpa = 0.0;
            if (dbms >= 90) {
                dbmsGpa = 4.25;
            } else if (dbms >= 80) {
                dbmsGpa = 4.00;
            } else if (dbms >= 75) {
                dbmsGpa = 3.70;
            } else if (dbms >= 70) {
                dbmsGpa = 3.30;
            } else if (dbms >= 65) {
                dbmsGpa = 3.00;
            } else if (dbms >= 60) {
                dbmsGpa = 2.70;
            } else if (dbms >= 55) {
                dbmsGpa = 2.30;
            } else if (dbms >= 50) {
                dbmsGpa = 2.00;
            } else if (dbms >= 45) {
                dbmsGpa = 1.70;
            } else if (dbms >= 40) {
                dbmsGpa = 1.30;
            } else if (dbms >= 30) {
                dbmsGpa = 1.00;
            } else if (dbms >= 20) {
                dbmsGpa = 0.70;
            } else {
                dbmsGpa = 0.00;
            }

            String gpaText = "";
            if (prf < 0 || dbms < 0) {
                gpaText = "N/A";
            } else {
                double gpa = (prfGpa + dbmsGpa) / 2.0;
                gpaText = String.format("%.2f", gpa);
            }

            System.out.printf("%-5d %-18s %-30s %-16s %-12d %-12d %-8s%n",(i + 1), tempRegNo[i], tempName[i], tempNic[i], prf, dbms, gpaText);
        }

        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        System.out.print("\nDo you want to return to the main menu (Y/N): ");
        char choice = input.next().charAt(0);
        if (choice == 'Y' || choice == 'y') {
            clearConsole();
            homePage();
            return;
        } else {
            clearConsole();
            reportGenerator();
            return;
        }
    }
    public static void modulereports() {
        while (true) {
            clearConsole();
            System.out.println("-----------------------------------------------------------------");
            System.out.println("|\t\t\tBatch-wise Student Report\t\t|");
            System.out.println("-----------------------------------------------------------------\n");

            for (int i = 0; i < batchNameArray.length; i++) {
                System.out.println("\n[" + (i + 1) + "] " + batchNameArray[i] + " Batch");
            }
            int exitOption = batchNameArray.length + 1;
            System.out.println("\n[" + exitOption + "] Exit");

            System.out.print("\nEnter an option to continue > ");
            int option = input.nextInt();

            if (option == exitOption) {
                clearConsole();
                reportGenerator();
                return;
            }

            if (option < 1 || option > batchNameArray.length) {
                System.out.println("\nWrong option...");
                System.out.print("Do you want to try again? (Y/N): ");
                char tryAgain = input.next().charAt(0);
                if (tryAgain == 'Y' || tryAgain == 'y') {
                    continue;
                } else {
                    clearConsole();
                    reportGenerator();
                    return;
                }
            }

            int selectedBatch = batchNameArray[option - 1];

           
            int count = 0;
            for (int i = 0; i < regNoArray.length; i++) {
                if (regNoArray[i].startsWith("PR24" + selectedBatch) || regNoArray[i].startsWith("OR24" + selectedBatch)) {
                    count++;
                }
            }

            clearConsole();
            System.out.println("-----------------------------------------------------------------------------------------------------------------");
            System.out.println("|\t\t\t\t\t" + selectedBatch + " Batch Student Report\t\t\t\t\t|");
            System.out.println("-----------------------------------------------------------------------------------------------------------------\n");

            if (count == 0) {
                System.out.println("\nNo students registered in " + selectedBatch + " Batch.");
            } else {
                String[] bRegNo = new String[count];
                String[] bName = new String[count];
                String[] bNic = new String[count];
                int[] bPrf = new int[count];
                int[] bDbms = new int[count];

                int index = 0;
                for (int i = 0; i < regNoArray.length; i++) {
                    if (regNoArray[i].startsWith("PR24" + selectedBatch) || regNoArray[i].startsWith("OR24" + selectedBatch)) {
                        bRegNo[index] = regNoArray[i];
                        bName[index] = nameArray[i];
                        bNic[index] = nicArray[i];
                        bPrf[index] = prfArray[i];
                        bDbms[index] = dbmsArray[i];
                        index++;
                    }
                }

              
                for (int i = 0; i < count - 1; i++) {
                    for (int j = 0; j < count - 1 - i; j++) {
                        if (bName[j].compareToIgnoreCase(bName[j + 1]) > 0) {
                            String sTemp = bName[j];
                            bName[j] = bName[j + 1];
                            bName[j + 1] = sTemp;

                            String rTemp = bRegNo[j];
                            bRegNo[j] = bRegNo[j + 1];
                            bRegNo[j + 1] = rTemp;

                            String nTemp = bNic[j];
                            bNic[j] = bNic[j + 1];
                            bNic[j + 1] = nTemp;

                            int pTemp = bPrf[j];
                            bPrf[j] = bPrf[j + 1];
                            bPrf[j + 1] = pTemp;

                            int dTemp = bDbms[j];
                            bDbms[j] = bDbms[j + 1];
                            bDbms[j + 1] = dTemp;
                        }
                    }
                }

                System.out.println("-----------------------------------------------------------------------------------------------------------------");
                System.out.printf("%-5s %-18s %-30s %-16s %-12s %-12s %-8s%n",
                        "No", "Registration No", "Student Name", "NIC", "PRF Marks", "DBMS Marks", "GPA");
                System.out.println("-----------------------------------------------------------------------------------------------------------------");

                for (int i = 0; i < count; i++) {
                    int prf = bPrf[i];
                    int dbms = bDbms[i];

                    double prfGpa = 0.0;
                    if (prf >= 90) {
                        prfGpa = 4.25;
                    } else if (prf >= 80) {
                        prfGpa = 4.00;
                    } else if (prf >= 75) {
                        prfGpa = 3.70;
                    } else if (prf >= 70) {
                        prfGpa = 3.30;
                    } else if (prf >= 65) {
                        prfGpa = 3.00;
                    } else if (prf >= 60) {
                        prfGpa = 2.70;
                    } else if (prf >= 55) {
                        prfGpa = 2.30;
                    } else if (prf >= 50) {
                        prfGpa = 2.00;
                    } else if (prf >= 45) {
                        prfGpa = 1.70;
                    } else if (prf >= 40) {
                        prfGpa = 1.30;
                    } else if (prf >= 30) {
                        prfGpa = 1.00;
                    } else if (prf >= 20) {
                        prfGpa = 0.70;
                    } else {
                        prfGpa = 0.00;
                    }

                    double dbmsGpa = 0.0;
                    if (dbms >= 90) {
                        dbmsGpa = 4.25;
                    } else if (dbms >= 80) {
                        dbmsGpa = 4.00;
                    } else if (dbms >= 75) {
                        dbmsGpa = 3.70;
                    } else if (dbms >= 70) {
                        dbmsGpa = 3.30;
                    } else if (dbms >= 65) {
                        dbmsGpa = 3.00;
                    } else if (dbms >= 60) {
                        dbmsGpa = 2.70;
                    } else if (dbms >= 55) {
                        dbmsGpa = 2.30;
                    } else if (dbms >= 50) {
                        dbmsGpa = 2.00;
                    } else if (dbms >= 45) {
                        dbmsGpa = 1.70;
                    } else if (dbms >= 40) {
                        dbmsGpa = 1.30;
                    } else if (dbms >= 30) {
                        dbmsGpa = 1.00;
                    } else if (dbms >= 20) {
                        dbmsGpa = 0.70;
                    } else {
                        dbmsGpa = 0.00;
                    }

                    String gpaText = "";
                    if (prf < 0 || dbms < 0) {
                        gpaText = "N/A";
                    } else {
                        double gpa = (prfGpa + dbmsGpa) / 2.0;
                        gpaText = String.format("%.2f", gpa);
                    }

                    System.out.printf("%-5d %-18s %-30s %-16s %-12d %-12d %-8s%n",
                            (i + 1), bRegNo[i], bName[i], bNic[i], prf, dbms, gpaText);
                }

                System.out.println("-----------------------------------------------------------------------------------------------------------------");
            }

            System.out.print("\nDo you want to another batch report (Y/N): ");
            char choice = input.next().charAt(0);
            if (choice == 'Y' || choice == 'y') {
                continue;
            } else {
                clearConsole();
                homePage();
                return;
            }
        }
    }
    public static void batchreport() {
			clearConsole();
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        System.out.println("|\t\t\t\t\tIndustry Training Eligibility Student Report\t\t\t\t|");
        System.out.println("-----------------------------------------------------------------------------------------------------------------\n");

        int eligibleCount = 0;

        for (int i = 0; i < regNoArray.length; i++) {
            int prf = prfArray[i];
            int dbms = dbmsArray[i];

            if (prf > 50 && dbms > 50) {
                double prfGpa = 0.0;
                if (prf >= 90) {
                    prfGpa = 4.25;
                } else if (prf >= 80) {
                    prfGpa = 4.00;
                } else if (prf >= 75) {
                    prfGpa = 3.70;
                } else if (prf >= 70) {
                    prfGpa = 3.30;
                } else if (prf >= 65) {
                    prfGpa = 3.00;
                } else if (prf >= 60) {
                    prfGpa = 2.70;
                } else if (prf >= 55) {
                    prfGpa = 2.30;
                } else if (prf >= 50) {
                    prfGpa = 2.00;
                } else if (prf >= 45) {
                    prfGpa = 1.70;
                } else if (prf >= 40) {
                    prfGpa = 1.30;
                } else if (prf >= 30) {
                    prfGpa = 1.00;
                } else if (prf >= 20) {
                    prfGpa = 0.70;
                } else {
                    prfGpa = 0.00;
                }

                double dbmsGpa = 0.0;
                if (dbms >= 90) {
                    dbmsGpa = 4.25;
                } else if (dbms >= 80) {
                    dbmsGpa = 4.00;
                } else if (dbms >= 75) {
                    dbmsGpa = 3.70;
                } else if (dbms >= 70) {
                    dbmsGpa = 3.30;
                } else if (dbms >= 65) {
                    dbmsGpa = 3.00;
                } else if (dbms >= 60) {
                    dbmsGpa = 2.70;
                } else if (dbms >= 55) {
                    dbmsGpa = 2.30;
                } else if (dbms >= 50) {
                    dbmsGpa = 2.00;
                } else if (dbms >= 45) {
                    dbmsGpa = 1.70;
                } else if (dbms >= 40) {
                    dbmsGpa = 1.30;
                } else if (dbms >= 30) {
                    dbmsGpa = 1.00;
                } else if (dbms >= 20) {
                    dbmsGpa = 0.70;
                } else {
                    dbmsGpa = 0.00;
                }

                double gpa = (prfGpa + dbmsGpa) / 2.0;

                if (gpa > 3.25) {
                    eligibleCount++;
                }
            }
        }

        String[] eRegNo = new String[eligibleCount];
        String[] eName = new String[eligibleCount];
        String[] eNic = new String[eligibleCount];
        int[] ePrf = new int[eligibleCount];
        int[] eDbms = new int[eligibleCount];
        double[] eGpa = new double[eligibleCount];

        int index = 0;
        for (int i = 0; i < regNoArray.length; i++) {
            int prf = prfArray[i];
            int dbms = dbmsArray[i];

            if (prf > 50 && dbms > 50) {
                double prfGpa = 0.0;
                if (prf >= 90) {
                    prfGpa = 4.25;
                } else if (prf >= 80) {
                    prfGpa = 4.00;
                } else if (prf >= 75) {
                    prfGpa = 3.70;
                } else if (prf >= 70) {
                    prfGpa = 3.30;
                } else if (prf >= 65) {
                    prfGpa = 3.00;
                } else if (prf >= 60) {
                    prfGpa = 2.70;
                } else if (prf >= 55) {
                    prfGpa = 2.30;
                } else if (prf >= 50) {
                    prfGpa = 2.00;
                } else if (prf >= 45) {
                    prfGpa = 1.70;
                } else if (prf >= 40) {
                    prfGpa = 1.30;
                } else if (prf >= 30) {
                    prfGpa = 1.00;
                } else if (prf >= 20) {
                    prfGpa = 0.70;
                } else {
                    prfGpa = 0.00;
                }

                double dbmsGpa = 0.0;
                if (dbms >= 90) {
                    dbmsGpa = 4.25;
                } else if (dbms >= 80) {
                    dbmsGpa = 4.00;
                } else if (dbms >= 75) {
                    dbmsGpa = 3.70;
                } else if (dbms >= 70) {
                    dbmsGpa = 3.30;
                } else if (dbms >= 65) {
                    dbmsGpa = 3.00;
                } else if (dbms >= 60) {
                    dbmsGpa = 2.70;
                } else if (dbms >= 55) {
                    dbmsGpa = 2.30;
                } else if (dbms >= 50) {
                    dbmsGpa = 2.00;
                } else if (dbms >= 45) {
                    dbmsGpa = 1.70;
                } else if (dbms >= 40) {
                    dbmsGpa = 1.30;
                } else if (dbms >= 30) {
                    dbmsGpa = 1.00;
                } else if (dbms >= 20) {
                    dbmsGpa = 0.70;
                } else {
                    dbmsGpa = 0.00;
                }

                double gpa = (prfGpa + dbmsGpa) / 2.0;

                if (gpa > 3.25) {
                    eRegNo[index] = regNoArray[i];
                    eName[index] = nameArray[i];
                    eNic[index] = nicArray[i];
                    ePrf[index] = prf;
                    eDbms[index] = dbms;
                    eGpa[index] = gpa;
                    index++;
                }
            }
        }

        for (int i = 0; i < eligibleCount - 1; i++) {
            for (int j = 0; j < eligibleCount - 1 - i; j++) {
                if (eRegNo[j].compareToIgnoreCase(eRegNo[j + 1]) > 0) {
                    String tempReg = eRegNo[j];
                    eRegNo[j] = eRegNo[j + 1];
                    eRegNo[j + 1] = tempReg;

                    String tempName = eName[j];
                    eName[j] = eName[j + 1];
                    eName[j + 1] = tempName;

                    String tempNic = eNic[j];
                    eNic[j] = eNic[j + 1];
                    eNic[j + 1] = tempNic;

                    int tempPrf = ePrf[j];
                    ePrf[j] = ePrf[j + 1];
                    ePrf[j + 1] = tempPrf;

                    int tempDbms = eDbms[j];
                    eDbms[j] = eDbms[j + 1];
                    eDbms[j + 1] = tempDbms;

                    double tempGpa = eGpa[j];
                    eGpa[j] = eGpa[j + 1];
                    eGpa[j + 1] = tempGpa;
                }
            }
        }

        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-5s %-18s %-30s %-16s %-12s %-12s %-8s%n","No", "Registration No", "Student Name", "NIC", "PRF Marks", "DBMS Marks", "GPA");
        System.out.println("-----------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < eligibleCount; i++) {
            System.out.printf("%-5d %-18s %-30s %-16s %-12d %-12d %-8.2f%n",(i + 1), eRegNo[i], eName[i], eNic[i], ePrf[i], eDbms[i], eGpa[i]);
        }

        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        System.out.print("\nDo you want to go to homepage (Y/N): ");
        char choice = input.next().charAt(0);
        if (choice == 'Y' || choice == 'y') {
            clearConsole();
            homePage();
            return;
        } else {
            clearConsole();
            reportGenerator();
            return;
        }
    }

    // main method
    public static void main(String args[]) {
        homePage();
    }
}
