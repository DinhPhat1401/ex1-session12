import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Staff> staffList = new ArrayList<Staff>();
        Scanner sc = new Scanner(System.in);

        // Dùng một biến đếm static/biến chạy để tự động tăng ID, không phụ thuộc vào staffList.size()
        int autoIncrementId = 1;

        while (true) {
            System.out.println("-----------------------------");
            System.out.println("1. Thêm mới");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Cập nhât thông tin");
            System.out.println("4. Xóa");
            System.out.println("5. Thoát");
            System.out.println("-----------------------------");
            System.out.print("Chọn chức năng: ");
            int choice = 0;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập một số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1:
                    boolean flag = true;
                    while (flag) {
                        System.out.println("-----------------------------");
                        System.out.println("1. Thêm mới giáo viên");
                        System.out.println("2. Thêm mới nhân viên");
                        System.out.println("-----------------------------");
                        System.out.print("Chọn loại nhân viên: ");
                        int subChoice = 0;
                        try {
                            subChoice = Integer.parseInt(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.err.println("Vui lòng nhập một số hợp lệ!");
                            continue;
                        }
                        switch (subChoice) {
                            case 1:
                                System.out.print("Nhập tên giáo viên: ");
                                String teacherName = sc.nextLine();
                                System.out.print("Nhập base salary: ");
                                double baseSalary = 1;
                                try {
                                    baseSalary = Double.parseDouble(sc.nextLine());
                                } catch (NumberFormatException e) {
                                    System.err.println("Vui lòng nhập một số hợp lệ!");
                                }
                                int teachingHours = 0;
                                System.out.print("Nhập số giờ dạy: ");
                                try {
                                        teachingHours = Integer.parseInt(sc.nextLine());
                                } catch (NumberFormatException e) {
                                    System.err.println("Vui lòng nhập một số hợp lệ!");
                                }
                                staffList.add(new Lecturer(autoIncrementId++, teacherName, baseSalary, teachingHours));
                                System.out.println("Đã thêm giáo viên: " + teacherName);
                                flag = false;
                                break;
                            case 2:
                                System.out.print("Nhập tên nhân viên: ");
                                String staffName = sc.nextLine();
                                System.out.print("Nhập bonus salary: ");
                                double bonus = 1;
                                try {
                                    bonus = Double.parseDouble(sc.nextLine());
                                } catch (NumberFormatException e) {
                                    System.err.println("Vui lòng nhập một số hợp lệ!");
                                }
                                baseSalary = 1;
                                try {
                                    baseSalary = Double.parseDouble(sc.nextLine());
                                } catch (NumberFormatException e) {
                                    System.err.println("Vui lòng nhập một số hợp lệ!");
                                }
                                staffList.add(new AdminStaff(autoIncrementId++, staffName, baseSalary, bonus));
                                System.out.println("Đã thêm nhân viên: " + staffName);
                                flag = false;
                                break;
                        }
                    }
                    break;
                case 2:
                    System.out.println("Hiển thị danh sách nhân viên");
                    if (staffList.isEmpty()) {
                        System.out.println("Danh sách trống.");
                    } else {
                        for (Staff staff : staffList) {
                            System.out.println("ID: " + staff.getId() + " | Nhân viên: " + staff.getName() + " | Tổng lương: " + staff.calculateTotalSalary());
                        }
                    }
                    break;
                case 3:
                    System.out.println("Cập nhật thông tin nhân viên");
                    System.out.print("Nhập ID cần cập nhật: ");
                    int updateId = 0;
                    try {
                        updateId = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.err.println("Vui lòng nhập một số hợp lệ!");
                        break;
                    }
                    Staff staffToUpdate = null;
                    for (Staff staff : staffList) {
                        if (staff.getId() == updateId) {
                            staffToUpdate = staff;
                            break;
                        }
                    }

                    if (staffToUpdate != null) {
                        if (staffToUpdate instanceof Lecturer) {
                            Lecturer lecturer = (Lecturer) staffToUpdate;
                            System.out.print("Nhập số giờ dạy mới: ");
                            int teachingHours = 0;
                            try {
                                teachingHours = Integer.parseInt(sc.nextLine());
                            } catch (NumberFormatException e) {
                                System.err.println("Vui lòng nhập một số hợp lệ!");
                            }
                            lecturer.setTeachingHours(teachingHours);
                            System.out.println("Đã cập nhật số giờ dạy cho giáo viên: " + lecturer.getName());
                        } else if (staffToUpdate instanceof AdminStaff) {
                            AdminStaff adminStaff = (AdminStaff) staffToUpdate;
                            System.out.print("Nhập bonus mới: ");
                            double bonus = 0;
                            try {
                                bonus = Double.parseDouble(sc.nextLine());
                            } catch (NumberFormatException e) {
                                System.err.println("Vui lòng nhập một số hợp lệ!");
                            }
                            adminStaff.setBonus(bonus);
                            System.out.println("Đã cập nhật bonus cho nhân viên: " + adminStaff.getName());
                        }
                    } else {
                        System.err.println("Không tìm thấy nhân viên với ID: " + updateId);
                    }
                    break;
                case 4:
                    System.out.println("Xóa nhân viên");
                    System.out.print("Nhập ID cần xóa: ");
                    int deleteId = 0;
                    try {
                        deleteId = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.err.println("Vui lòng nhập một số hợp lệ!");
                        break;
                    }

                    Staff staffToDelete = null;
                    for (Staff staff : staffList) {
                        if (staff.getId() == deleteId) {
                            staffToDelete = staff;
                            break;
                        }
                    }

                    if (staffToDelete != null) {
                        staffList.remove(staffToDelete);
                        System.out.println("Đã xóa nhân viên: " + staffToDelete.getName());
                    } else {
                        System.err.println("Không tìm thấy nhân viên với ID: " + deleteId);
                    }
                    break;
                case 5:
                    System.out.println("Thoát chương trình (Y/n)?");
                    String exitChoice = sc.nextLine();
                     if (exitChoice.equalsIgnoreCase("Y")) {
                        System.out.println("Đang thoát chương trình...");
                         sc.close();
                         return;
                    } else if (exitChoice.equalsIgnoreCase("n")) {
                        System.out.println("Tiếp tục chương trình...");
                    }
                     break;
                default:
                    System.err.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
            }
        }
    }
}