import classes.Faculty;
import classes.Institute;
import classes.ResearchAssociate;


public class Main {


    public static void main(String[] args) {
        Faculty faculty = new Faculty("ФКН");

        Institute[] institutes = new Institute[] {
                new Institute("ТОИЗ", "297"),
                new Institute("ИС", "387"),
                new Institute("ЦТ", "311п"),
                new Institute("ИТУ", "312п"),
                new Institute("ПиИТ", "380")
        };

        faculty.setInstitutes(institutes);

        ResearchAssociate[] employees = new ResearchAssociate[] {
                new ResearchAssociate(1001, "Махортов Сергей Дмитриевич", "Защита информации"),
                new ResearchAssociate(1002, "Борисов Александр Дмитриевич", "Моделирование систем"),
                new ResearchAssociate(1003, "Вахтин Алексей Александрович", "Интеллектуальные системы"),
                new ResearchAssociate(1004, "Гавшин Алексей Леонидович", "Распознавание образов"),
                new ResearchAssociate(1005, "Дылевский Александр Вячеславович", "Технологии обработки информации")
        };

        institutes[4].setEmployees(employees);

        printInstitutes(faculty);
        printEmployees(institutes[4]);
    }

    private static void printInstitutes(Faculty faculty) {
        System.out.println("Кафедры на факультете " + faculty.getName() + ":");
        System.out.println("=".repeat(30));

        Institute[] facultyInstitutes = faculty.getInstitutes();
        for (Institute institute : facultyInstitutes) {
            System.out.println("- " + institute.getName());
        }

        System.out.println();
    }

    private static void printEmployees(Institute institute) {
        System.out.println("Сотрудники кафедры " + institute.getName() + ":");
        System.out.println("=".repeat(40));

        ResearchAssociate[] instituteEmployees = institute.getEmployees();
        for (int i = 0; i < instituteEmployees.length; i++) {
            System.out.printf("№%d %s%n",
                    instituteEmployees[i].getSsNo(),
                    instituteEmployees[i].getName());
        }
    }
}
