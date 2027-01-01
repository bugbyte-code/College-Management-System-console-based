
import java.io.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Node {
    int rollno, year;
    String f_name, l_name, branch, email, cont_no, pass;
    Node next;

    Node(String f, String l, int r, String b,
         String e, String c, String p, int y) {

        f_name = f;
        l_name = l;
        rollno = r;
        branch = b;
        email = e;
        cont_no = c;
        pass = p;
        year = y;
        next = null;
    }
}

class FeeNode {
    int s_id, tu_fee, l_fee, t_fee, a_fee;
    int paidAmount;
    String transactionHistory = "";
    FeeNode next;

    FeeNode(int id, int tu, int hostel, int transport, int library) {
        s_id = id;
        tu_fee = tu;
        l_fee = hostel;
        t_fee = transport;
        a_fee = library;
        paidAmount = 0;
        next = null;
    }
}


class StaffNode {
    int staffId;
    String name, username, password, department;
    StaffNode next;

    StaffNode(int id, String n, String u, String p, String d) {
        staffId = id;
        name = n;
        username = u;
        password = p;
        department = d;
        next = null;
    }
}

class MarkNode {
    int rollNo, marks, maxMarks;
    String subject;
    MarkNode next;

    MarkNode(int roll, String sub, int m, int max) {
        rollNo = roll;
        subject = sub;
        marks = m;
        maxMarks = max;
        next = null;
    }
}

class LL {

    static Scanner sc = new Scanner(System.in);
    static FeeNode fhead = null;
    static StaffNode staffHead = null;
    static MarkNode marksHead = null;

    static final String STUDENT_FILE = "student.txt";
    static final String FEE_FILE = "studentfee.txt";
    static final String TRANSACTION_FILE = "transactions.txt";
    static final String STAFF_FILE = "staff.txt";
    static final String MARKS_FILE = "marks.txt";

    // =====================================
    // CREATE FILES IF THEY DO NOT EXIST
    // =====================================

    static void createFiles() throws IOException {
        File studentFile = new File(STUDENT_FILE);
        File feeFile = new File(FEE_FILE);
        File transactionFile = new File(TRANSACTION_FILE);
        File staffFile = new File(STAFF_FILE);
        File marksFile = new File(MARKS_FILE);

        if (studentFile.createNewFile()) {
            System.out.println("student.txt created.");
        }

        if (feeFile.createNewFile()) {
            System.out.println("studentfee.txt created.");
        }

        if (transactionFile.createNewFile()) {
            System.out.println("transactions.txt created.");
        }
        if (staffFile.createNewFile()) {
            System.out.println("staff.txt created.");
        }
        if (marksFile.createNewFile()) {
            System.out.println("marks.txt created.");
        }
    }

    // =====================================
    // 1. STORE NEW STUDENT RECORDS
    // =====================================

    static Node store() throws IOException {

        Node head = null, temp = null;

        System.out.println("Enter number of students:");
        int n = sc.nextInt();

        BufferedWriter bw = new BufferedWriter(
            new FileWriter(STUDENT_FILE, false)
        );

        for (int i = 1; i <= n; i++) {

            System.out.println("Enter FirstName, LastName, Rollno, Branch, Email, Contact, Password, Year:");

            String f = sc.next();
            String l = sc.next();
            int r = sc.nextInt();
            String b = sc.next();
            String e = sc.next();
            String c = sc.next();
            String p = sc.next();
            int y = sc.nextInt();

            Node newNode = new Node(f, l, r, b, e, c, p, y);

            if (head == null) {
                head = newNode;
                temp = newNode;
            } else {
                temp.next = newNode;
                temp = newNode;
            }

            bw.write(f + "\t" + l + "\t" + r + "\t" +
                     b + "\t" + e + "\t" + c + "\t" +
                     p + "\t" + y);

            bw.newLine();
        }

        bw.close();

        System.out.println("Student records saved permanently!");

        return head;
    }

    // =====================================
    // ADD A NEW STUDENT (ADMIN)
    // =====================================

    static Node addStudent(Node head) throws IOException {

        System.out.println("\nEnter First Name:");
        String f = sc.next();
        System.out.println("Enter Last Name:");
        String l = sc.next();
        System.out.println("Enter Roll Number:");
        int r = sc.nextInt();

        // Check whether the roll number already exists.
        Node temp = head;
        while (temp != null) {
            if (temp.rollno == r) {
                System.out.println("A student with this roll number already exists!");
                return head;
            }
            temp = temp.next;
        }

        System.out.println("Enter Branch:");
        String b = sc.next();
        System.out.println("Enter Email:");
        String e = sc.next();
        System.out.println("Enter Contact Number:");
        String c = sc.next();
        System.out.println("Set Student Password:");
        String p = sc.next();
        System.out.println("Enter Year:");
        int y = sc.nextInt();

        Node newNode = new Node(f, l, r, b, e, c, p, y);

        // Append the new student to the end of the linked list.
        if (head == null) {
            head = newNode;
        } else {
            temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }

        // Create the corresponding fee record for this student.
        System.out.println("Enter Tuition, Hostel, Transport and Library Fees:");
        int tuition = sc.nextInt();
        int hostel = sc.nextInt();
        int transport = sc.nextInt();
        int library = sc.nextInt();

        FeeNode newFee = new FeeNode(r, tuition, hostel, transport, library);

        if (fhead == null) {
            fhead = newFee;
        } else {
            FeeNode feeTemp = fhead;
            while (feeTemp.next != null) {
                feeTemp = feeTemp.next;
            }
            feeTemp.next = newFee;
        }

        // Save both records immediately without removing existing records.
        updateFile(head);
        updateFeeFile(fhead);

        System.out.println("New student added successfully!");
        System.out.println("Student username: " + r);
        System.out.println("Student password: " + p);

        return head;
    }

    // =====================================
    // 2. LOAD EXISTING STUDENT RECORDS
    // =====================================

    static Node loadStudents() throws IOException {

        Node head = null, temp = null;

        File file = new File(STUDENT_FILE);

        if (!file.exists()) {
            return null;
        }

        BufferedReader br = new BufferedReader(
            new FileReader(file)
        );

        String line;

        while ((line = br.readLine()) != null) {

            if (line.trim().isEmpty()) {
                continue;
            }

            String[] data = line.split("\t", -1);

            if (data.length != 8) {
                System.out.println("Invalid student record skipped.");
                continue;
            }

            Node newNode = new Node(
                data[0],
                data[1],
                Integer.parseInt(data[2]),
                data[3],
                data[4],
                data[5],
                data[6],
                Integer.parseInt(data[7])
            );

            if (head == null) {
                head = newNode;
                temp = newNode;
            } else {
                temp.next = newNode;
                temp = newNode;
            }
        }

        br.close();

        return head;
    }

    // =====================================
    // 3. UPDATE STUDENT FILE
    // =====================================

    static void updateFile(Node head) throws IOException {

        BufferedWriter bw = new BufferedWriter(
            new FileWriter(STUDENT_FILE, false)
        );

        Node temp = head;

        while (temp != null) {

            bw.write(
                temp.f_name + "\t" +
                temp.l_name + "\t" +
                temp.rollno + "\t" +
                temp.branch + "\t" +
                temp.email + "\t" +
                temp.cont_no + "\t" +
                temp.pass + "\t" +
                temp.year
            );

            bw.newLine();
            temp = temp.next;
        }

        bw.close();

        System.out.println("Student file updated successfully!");
    }

    // =====================================
    // 4. SEARCH STUDENT
    // =====================================

    static void search(Node head) {

        System.out.println("Enter rollno to search:");
        int k = sc.nextInt();

        Node temp = head;

        while (temp != null) {

            if (temp.rollno == k) {

                System.out.println("\n--- STUDENT DETAILS ---");

                System.out.println("First Name: " + temp.f_name);
                System.out.println("Last Name: " + temp.l_name);
                System.out.println("Roll No: " + temp.rollno);
                System.out.println("Branch: " + temp.branch);
                System.out.println("Email: " + temp.email);
                System.out.println("Contact: " + temp.cont_no);
                System.out.println("Year: " + temp.year);

                return;
            }

            temp = temp.next;
        }

        System.out.println("Student not found!");
    }

    // =====================================
    // 5. DISPLAY STUDENTS
    // =====================================

    static void display() throws IOException {

        System.out.println("\n--- ALL STUDENT RECORDS ---");

        File file = new File(STUDENT_FILE);

        if (!file.exists() || file.length() == 0) {
            System.out.println("No student records found.");
            return;
        }

        BufferedReader br = new BufferedReader(
            new FileReader(file)
        );

        String line;

        while ((line = br.readLine()) != null) {
            System.out.println(line.replace("\t", " | "));
        }

        br.close();
    }

    // =====================================
    // 6. MODIFY STUDENT
    // =====================================

    static void modify(Node head) throws IOException {

        System.out.println("Enter rollno:");
        int roll = sc.nextInt();

        Node temp = head;

        while (temp != null) {

            if (temp.rollno == roll) {

                System.out.println(
                    "1.FirstName 2.LastName 3.Branch " +
                    "4.Email 5.Contact 6.Password 7.Year"
                );

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("Enter new FirstName:");
                        temp.f_name = sc.next();
                        break;

                    case 2:
                        System.out.println("Enter new LastName:");
                        temp.l_name = sc.next();
                        break;

                    case 3:
                        System.out.println("Enter new Branch:");
                        temp.branch = sc.next();
                        break;

                    case 4:
                        System.out.println("Enter new Email:");
                        temp.email = sc.next();
                        break;

                    case 5:
                        System.out.println("Enter new Contact:");
                        temp.cont_no = sc.next();
                        break;

                    case 6:
                        System.out.println("Enter new Password:");
                        temp.pass = sc.next();
                        break;

                    case 7:
                        System.out.println("Enter new Year:");
                        temp.year = sc.nextInt();
                        break;

                    default:
                        System.out.println("Invalid option!");
                        return;
                }

                updateFile(head);

                System.out.println("Student modified successfully!");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Student not found!");
    }

    // =====================================
    // DELETE THE CORRESPONDING FEE RECORD
    // =====================================

    static void deleteFeeRecord(int roll) throws IOException {

        if (fhead == null) {
            return;
        }

        if (fhead.s_id == roll) {
            fhead = fhead.next;
            updateFeeFile(fhead);
            return;
        }

        FeeNode temp = fhead;

        while (temp.next != null) {
            if (temp.next.s_id == roll) {
                temp.next = temp.next.next;
                updateFeeFile(fhead);
                return;
            }
            temp = temp.next;
        }
    }

    // =====================================
    // 7. DELETE STUDENT
    // =====================================

    static Node delete(Node head) throws IOException {

        System.out.println("Enter rollno to delete:");
        int roll = sc.nextInt();

        if (head == null) {
            System.out.println("List is empty!");
            return null;
        }

        if (head.rollno == roll) {

            head = head.next;

            deleteFeeRecord(roll);
            deleteMarksForStudent(roll);
            updateFile(head);

            System.out.println("Deleted successfully!");
            return head;
        }

        Node temp = head;

        while (temp.next != null) {

            if (temp.next.rollno == roll) {

                temp.next = temp.next.next;

                deleteFeeRecord(roll);
                deleteMarksForStudent(roll);
                updateFile(head);

                System.out.println("Deleted successfully!");
                return head;
            }

            temp = temp.next;
        }

        System.out.println("Student not found!");

        return head;
    }

    // =====================================
    // 8. STORE INITIAL FEE RECORDS
    // =====================================

    static FeeNode storeFee() throws IOException {

        FeeNode head = null, temp = null;

        System.out.println("Enter number of fee records:");
        int n = sc.nextInt();

        BufferedWriter bw = new BufferedWriter(
            new FileWriter(FEE_FILE, false)
        );

        for (int i = 1; i <= n; i++) {

            System.out.println(
                "Enter Student ID, Tuition, Hostel, Transport, Library Fee:"
            );

            int id = sc.nextInt();
            int tuition = sc.nextInt();
            int hostel = sc.nextInt();
            int transport = sc.nextInt();
            int library = sc.nextInt();

            FeeNode newNode = new FeeNode(
                id, tuition, hostel, transport, library
            );

            if (head == null) {
                head = newNode;
                temp = newNode;
            } else {
                temp.next = newNode;
                temp = newNode;
            }

            int total = tuition + hostel + transport + library;

            bw.write(id + "\t" + tuition + "\t" +
                     hostel + "\t" + transport + "\t" +
                     library + "\t0\t" + total);

            bw.newLine();
        }

        bw.close();

        System.out.println("Fee records saved successfully!");

        return head;
    }

    // =====================================
    // 9. LOAD EXISTING FEE RECORDS
    // =====================================

    static FeeNode loadFees() throws IOException {

        FeeNode head = null, temp = null;

        File file = new File(FEE_FILE);

        if (!file.exists()) {
            return null;
        }

        BufferedReader br = new BufferedReader(
            new FileReader(file)
        );

        String line;

        while ((line = br.readLine()) != null) {

            if (line.trim().isEmpty()) {
                continue;
            }

            String[] data = line.split("\t", -1);

            if (data.length < 7) {
                System.out.println("Invalid fee record skipped.");
                continue;
            }

            FeeNode newNode = new FeeNode(
                Integer.parseInt(data[0]),
                Integer.parseInt(data[1]),
                Integer.parseInt(data[2]),
                Integer.parseInt(data[3]),
                Integer.parseInt(data[4])
            );

            newNode.paidAmount = Integer.parseInt(data[5]);

            if (head == null) {
                head = newNode;
                temp = newNode;
            } else {
                temp.next = newNode;
                temp = newNode;
            }
        }

        br.close();

        return head;
    }

    // =====================================
    // 10. UPDATE FEE FILE
    // =====================================

    static void updateFeeFile(FeeNode head) throws IOException {

        BufferedWriter bw = new BufferedWriter(
            new FileWriter(FEE_FILE, false)
        );

        FeeNode temp = head;

        while (temp != null) {

            int total = temp.tu_fee + temp.l_fee +
                        temp.t_fee + temp.a_fee;

            int balance = total - temp.paidAmount;

            bw.write(
                temp.s_id + "\t" +
                temp.tu_fee + "\t" +
                temp.l_fee + "\t" +
                temp.t_fee + "\t" +
                temp.a_fee + "\t" +
                temp.paidAmount + "\t" +
                balance
            );

            bw.newLine();

            temp = temp.next;
        }

        bw.close();

        System.out.println("Fee file updated successfully!");
    }

    // =====================================
    // 11. LOAD TRANSACTION HISTORY
    // =====================================

    static void loadTransactions() throws IOException {

        File file = new File(TRANSACTION_FILE);

        if (!file.exists()) {
            return;
        }

        BufferedReader br = new BufferedReader(
            new FileReader(file)
        );

        String line;

        while ((line = br.readLine()) != null) {

            if (line.trim().isEmpty()) {
                continue;
            }

            String[] data = line.split("\t", -1);

            if (data.length != 5) {
                continue;
            }

            int id = Integer.parseInt(data[1]);

            FeeNode temp = fhead;

            while (temp != null) {

                if (temp.s_id == id) {

                    temp.transactionHistory +=
                        "Transaction Number: " + data[0] + "\n" +
                        "Student ID: " + data[1] + "\n" +
                        "Payment Amount: " + data[2] + "\n" +
                        "Transaction Date: " + data[3] + "\n" +
                        "Remaining Balance: " + data[4] + "\n\n";

                    break;
                }

                temp = temp.next;
            }
        }

        br.close();
    }

    // =====================================
    // 12. SEARCH FEE DETAILS
    // =====================================

    static FeeNode searchFee() {

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();

        FeeNode temp = fhead;

        while (temp != null) {

            if (temp.s_id == id) {

                int total = temp.tu_fee + temp.l_fee +
                            temp.t_fee + temp.a_fee;

                int balance = total - temp.paidAmount;

                System.out.println("\n--- STUDENT FEE DETAILS ---");

                System.out.println("Student ID: " + temp.s_id);
                System.out.println("Tuition Fee: " + temp.tu_fee);
                System.out.println("Hostel Fee: " + temp.l_fee);
                System.out.println("Transport Fee: " + temp.t_fee);
                System.out.println("Library Fee: " + temp.a_fee);
                System.out.println("Total Fee: " + total);
                System.out.println("Amount Paid: " + temp.paidAmount);
                System.out.println("Remaining Balance: " + balance);

                System.out.println("\n--- TRANSACTION HISTORY ---");

                if (temp.transactionHistory.isEmpty()) {
                    System.out.println("No transactions yet.");
                } else {
                    System.out.println(temp.transactionHistory);
                }

                return temp;
            }

            temp = temp.next;
        }

        System.out.println("Student ID not found!");

        return null;
    }

    // =====================================
    // 13. ADD PAYMENT TRANSACTION
    // =====================================

    static void addTransaction() throws IOException {

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();

        FeeNode temp = fhead;

        while (temp != null) {

            if (temp.s_id == id) {

                int total = temp.tu_fee + temp.l_fee +
                            temp.t_fee + temp.a_fee;

                int balance = total - temp.paidAmount;

                System.out.println("\n--- FEE DETAILS ---");
                System.out.println("Total Fee: " + total);
                System.out.println("Already Paid: " + temp.paidAmount);
                System.out.println("Remaining Balance: " + balance);

                if (balance == 0) {
                    System.out.println("All fees are paid!");
                    return;
                }

                System.out.println("Enter Payment Amount:");
                int amount = sc.nextInt();

                if (amount <= 0 || amount > balance) {
                    System.out.println("Invalid payment amount!");
                    return;
                }

                String transactionNumber = "TNX-" +
                    UUID.randomUUID().toString()
                    .substring(0, 8).toUpperCase();

                LocalDateTime now = LocalDateTime.now();

                DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern(
                        "dd-MMM-yyyy_hh:mm_a"
                    );

                String date = now.format(formatter);

                temp.paidAmount += amount;

                int remaining = total - temp.paidAmount;

                String details =
                    "Transaction Number: " + transactionNumber + "\n" +
                    "Student ID: " + id + "\n" +
                    "Payment Amount: " + amount + "\n" +
                    "Transaction Date: " + date + "\n" +
                    "Remaining Balance: " + remaining + "\n\n";

                temp.transactionHistory += details;

                // Save transaction permanently

                BufferedWriter bw = new BufferedWriter(
                    new FileWriter(TRANSACTION_FILE, true)
                );

                bw.write(
                    transactionNumber + "\t" +
                    id + "\t" +
                    amount + "\t" +
                    date + "\t" +
                    remaining
                );

                bw.newLine();
                bw.close();

                // Update fee file permanently

                updateFeeFile(fhead);

                // Print receipt

                System.out.println("\n========== PAYMENT RECEIPT ==========");

                System.out.println("Transaction Number: " + transactionNumber);
                System.out.println("Student ID: " + id);
                System.out.println("Payment Amount: " + amount);
                System.out.println("Total Fee: " + total);
                System.out.println("Total Paid: " + temp.paidAmount);
                System.out.println("Remaining Balance: " + remaining);
                System.out.println("Transaction Date: " + date);

                System.out.println("Payment Successful!");

                return;
            }

            temp = temp.next;
        }

        System.out.println("Student ID not found!");
    }


    // =====================================
    // STAFF FILE: LOAD, SAVE AND ADMIN OPERATIONS
    // =====================================

    static StaffNode loadStaff() throws IOException {
        StaffNode head = null, tail = null;

        try (BufferedReader br = new BufferedReader(new FileReader(STAFF_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split("\t", -1);
                if (data.length != 5) {
                    System.out.println("Invalid staff record skipped.");
                    continue;
                }

                try {
                    StaffNode node = new StaffNode(
                        Integer.parseInt(data[0]), data[1], data[2], data[3], data[4]
                    );
                    if (head == null) head = node;
                    else tail.next = node;
                    tail = node;
                } catch (NumberFormatException ex) {
                    System.out.println("Invalid staff ID skipped.");
                }
            }
        }
        return head;
    }

    static void saveStaff() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(STAFF_FILE, false))) {
            StaffNode temp = staffHead;
            while (temp != null) {
                bw.write(temp.staffId + "\t" + temp.name + "\t" +
                         temp.username + "\t" + temp.password + "\t" +
                         temp.department);
                bw.newLine();
                temp = temp.next;
            }
        }
    }

    static void addStaff() throws IOException {
        System.out.println("Enter Staff ID:");
        int id = sc.nextInt();

        StaffNode temp = staffHead;
        while (temp != null) {
            if (temp.staffId == id) {
                System.out.println("Staff ID already exists!");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Enter Staff Name (single word):");
        String name = sc.next();
        System.out.println("Set Staff Username:");
        String username = sc.next();

        temp = staffHead;
        while (temp != null) {
            if (temp.username.equals(username)) {
                System.out.println("Username already exists!");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Set Staff Password:");
        String password = sc.next();
        System.out.println("Enter Department:");
        String department = sc.next();

        StaffNode node = new StaffNode(id, name, username, password, department);
        if (staffHead == null) {
            staffHead = node;
        } else {
            temp = staffHead;
            while (temp.next != null) temp = temp.next;
            temp.next = node;
        }

        saveStaff();
        System.out.println("Staff member added and saved successfully.");
    }

    static void displayStaff() {
        if (staffHead == null) {
            System.out.println("No staff records found.");
            return;
        }

        System.out.println("\n--- STAFF RECORDS (ADMIN ONLY) ---");
        StaffNode temp = staffHead;
        while (temp != null) {
            System.out.println("Staff ID: " + temp.staffId);
            System.out.println("Name: " + temp.name);
            System.out.println("Username: " + temp.username);
            System.out.println("Department: " + temp.department);
            System.out.println("-----------------------------");
            temp = temp.next;
        }
    }

    // =====================================
    // STAFF LOGIN
    // =====================================

    static boolean staffLogin() {
        System.out.println("Enter Staff Username:");
        String username = sc.next();
        System.out.println("Enter Staff Password:");
        String password = sc.next();

        StaffNode temp = staffHead;
        while (temp != null) {
            if (temp.username.equals(username) && temp.password.equals(password)) {
                System.out.println("Welcome, " + temp.name + "!");
                return true;
            }
            temp = temp.next;
        }

        System.out.println("Invalid staff username or password.");
        return false;
    }

    // =====================================
    // MARKS FILE: LOAD AND SAVE
    // Format: rollNo, subject, marks, maximumMarks
    // =====================================

    static MarkNode loadMarks() throws IOException {
        MarkNode head = null, tail = null;

        try (BufferedReader br = new BufferedReader(new FileReader(MARKS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split("\t", -1);
                if (data.length != 4) {
                    System.out.println("Invalid marks record skipped.");
                    continue;
                }

                try {
                    MarkNode node = new MarkNode(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2]),
                        Integer.parseInt(data[3])
                    );
                    if (head == null) head = node;
                    else tail.next = node;
                    tail = node;
                } catch (NumberFormatException ex) {
                    System.out.println("Invalid marks record skipped.");
                }
            }
        }
        return head;
    }

    static void saveMarks() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(MARKS_FILE, false))) {
            MarkNode temp = marksHead;
            while (temp != null) {
                bw.write(temp.rollNo + "\t" + temp.subject + "\t" +
                         temp.marks + "\t" + temp.maxMarks);
                bw.newLine();
                temp = temp.next;
            }
        }
    }

    static boolean studentExists(Node head, int roll) {
        Node temp = head;
        while (temp != null) {
            if (temp.rollno == roll) return true;
            temp = temp.next;
        }
        return false;
    }

    static void addOrUpdateMarks(Node studentHead) throws IOException {
        System.out.println("Enter Student Roll Number:");
        int roll = sc.nextInt();

        if (!studentExists(studentHead, roll)) {
            System.out.println("Student roll number not found!");
            return;
        }

        System.out.println("Enter Subject Name (single word):");
        String subject = sc.next();

        System.out.println("Enter Maximum Marks:");
        int maxMarks = sc.nextInt();
        if (maxMarks <= 0) {
            System.out.println("Maximum marks must be greater than zero.");
            return;
        }

        System.out.println("Enter Marks Obtained:");
        int marks = sc.nextInt();
        if (marks < 0 || marks > maxMarks) {
            System.out.println("Marks must be between 0 and " + maxMarks + ".");
            return;
        }

        MarkNode temp = marksHead;
        while (temp != null) {
            if (temp.rollNo == roll && temp.subject.equalsIgnoreCase(subject)) {
                temp.marks = marks;
                temp.maxMarks = maxMarks;
                saveMarks();
                System.out.println("Marks updated successfully!");
                return;
            }
            temp = temp.next;
        }

        MarkNode node = new MarkNode(roll, subject, marks, maxMarks);
        if (marksHead == null) {
            marksHead = node;
        } else {
            temp = marksHead;
            while (temp.next != null) temp = temp.next;
            temp.next = node;
        }

        saveMarks();
        System.out.println("Marks added successfully!");
    }

    static void displayMarks(Node studentHead) {
        System.out.println("Enter Student Roll Number:");
        int roll = sc.nextInt();

        if (!studentExists(studentHead, roll)) {
            System.out.println("Student not found!");
            return;
        }

        MarkNode temp = marksHead;
        boolean found = false;

        System.out.println("\n--- MARKS DETAILS ---");
        while (temp != null) {
            if (temp.rollNo == roll) {
                found = true;
                double percentage = (temp.marks * 100.0) / temp.maxMarks;
                System.out.println("Subject: " + temp.subject);
                System.out.println("Marks: " + temp.marks + "/" + temp.maxMarks);
                System.out.printf("Percentage: %.2f%%%n", percentage);
                System.out.println("----------------------");
            }
            temp = temp.next;
        }

        if (!found) System.out.println("No marks entered for this student yet.");
    }

    static void deleteMarksForStudent(int roll) throws IOException {
        while (marksHead != null && marksHead.rollNo == roll) {
            marksHead = marksHead.next;
        }

        MarkNode temp = marksHead;
        while (temp != null && temp.next != null) {
            if (temp.next.rollNo == roll) temp.next = temp.next.next;
            else temp = temp.next;
        }
        saveMarks();
    }

    // =====================================
    // STAFF INTERFACE: MARKS ACCESS
    // =====================================

    static void staffInterface(Node head) throws IOException {
        if (!staffLogin()) return;

        int choice;
        do {
            System.out.println("\n===== STAFF MENU =====");
            System.out.println("1. Search Student");
            System.out.println("2. Display Students");
            System.out.println("3. Add / Update Student Marks");
            System.out.println("4. View Student Marks");
            System.out.println("5. Exit");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    search(head);
                    break;
                case 2:
                    display();
                    break;
                case 3:
                    addOrUpdateMarks(head);
                    break;
                case 4:
                    displayMarks(head);
                    break;
                case 5:
                    System.out.println("Staff Logout!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    // =====================================
    // 14. ADMIN LOGIN
    // =====================================

    static boolean adminLogin() {

        System.out.println("Enter Admin Username:");
        String username = sc.next();

        System.out.println("Enter Admin Password:");
        String password = sc.next();

        if (username.equals("admin") &&
            password.equals("1234")) {

            System.out.println("Admin Login Successful!");
            return true;
        }

        System.out.println("Invalid Username or Password!");

        return false;
    }

    // =====================================
    // 15. ADMIN INTERFACE
    // =====================================

    static Node adminInterface(Node head) throws IOException {

        if (!adminLogin()) {
            return head;
        }

        int choice;

        do {

            System.out.println("\n===== ADMIN MENU =====");

            System.out.println("1. Add New Student");
            System.out.println("2. Search Student");
            System.out.println("3. Modify Student");
            System.out.println("4. Display Students");
            System.out.println("5. Delete Student");
            System.out.println("6. Fee Card");
            System.out.println("7. Search Fee Details");
            System.out.println("8. Add Transaction");
            System.out.println("9. Add Staff");
            System.out.println("10. Display Staff Details");
            System.out.println("11. Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    head = addStudent(head);
                    break;

                case 2:
                    search(head);
                    break;

                case 3:
                    modify(head);
                    break;

                case 4:
                    display();
                    break;

                case 5:
                    head = delete(head);
                    break;

                case 6:
                    displayFee();
                    break;

                case 7:
                    searchFee();
                    break;

                case 8:
                    addTransaction();
                    break;

                case 9:
                    addStaff();
                    break;

                case 10:
                    displayStaff();
                    break;

                case 11:
                    System.out.println("Admin Logout!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 11);

        return head;
    }

    // =====================================
    // 16. DISPLAY FEE CARD
    // =====================================

    static void displayFee() {

        FeeNode temp = fhead;

        if (temp == null) {
            System.out.println("No fee records available.");
            return;
        }

        while (temp != null) {

            int total = temp.tu_fee + temp.l_fee +
                        temp.t_fee + temp.a_fee;

            System.out.println("\nStudent ID: " + temp.s_id);
            System.out.println("Total Fee: " + total);
            System.out.println("Paid: " + temp.paidAmount);
            System.out.println("Balance: " + (total - temp.paidAmount));

            temp = temp.next;
        }
    }

    // =====================================
    // 18. STUDENT INTERFACE
    // =====================================

    static void studentInterface(Node head) {

        System.out.println("Enter your Rollno:");
        int roll = sc.nextInt();

        System.out.println("Enter your Password:");
        String password = sc.next();

        Node temp = head;

        while (temp != null) {

            if (temp.rollno == roll &&
                temp.pass.equals(password)) {

                System.out.println("\n--- STUDENT PROFILE ---");

                System.out.println("First Name: " + temp.f_name);
                System.out.println("Last Name: " + temp.l_name);
                System.out.println("Roll No: " + temp.rollno);
                System.out.println("Branch: " + temp.branch);
                System.out.println("Email: " + temp.email);
                System.out.println("Contact: " + temp.cont_no);
                System.out.println("Year: " + temp.year);

                return;
            }

            temp = temp.next;
        }

        System.out.println("Invalid Rollno or Password!");
    }

    // =====================================
    // 19. MAIN METHOD
    // =====================================

    public static void main(String[] args) throws IOException {

        System.out.println("\n===== COLLEGE MANAGEMENT SYSTEM =====");

        // Create files only when they do not already exist.
        // Existing records are preserved.
        createFiles();

        // Load student records

        Node head = loadStudents();

        if (head == null) {

            System.out.println("No student records found.");

            head = store();

        } else {

            System.out.println("Existing student records loaded!");
        }

        // Load fee records

        fhead = loadFees();

        if (fhead == null) {

            System.out.println("No fee records found.");

            fhead = storeFee();

        } else {

            System.out.println("Existing fee records loaded!");
        }

        // Load previous transactions, staff and marks

        loadTransactions();
        staffHead = loadStaff();
        marksHead = loadMarks();

        System.out.println("Transaction history loaded!");
        System.out.println("Staff records loaded!");
        System.out.println("Marks records loaded!");

        // Main menu

        int choice;

        do {

            System.out.println("\n===== USER LOGIN =====");

            System.out.println("1. Admin");
            System.out.println("2. Staff");
            System.out.println("3. Student");
            System.out.println("4. Exit");

            System.out.println("Select User:");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    head = adminInterface(head);
                    break;

                case 2:
                    staffInterface(head);
                    break;

                case 3:
                    studentInterface(head);
                    break;

                case 4:
                    System.out.println("Application Closed!");
                    break;

                default:
                    System.out.println("Invalid User Selection!");
            }

        } while (choice != 4);

        sc.close();
    }
}
