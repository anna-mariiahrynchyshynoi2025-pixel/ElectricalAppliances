package appliances.command;

public class HelpCommand implements Command {

    @Override
    public void execute() {
        System.out.println("\n=== ДОВІДКА ===");
        System.out.println("1  — Додати електроприлад");
        System.out.println("2  — Редагувати електроприлад");
        System.out.println("3  — Видалити електроприлад");
        System.out.println("4  — Показати всі електроприлади");
        System.out.println("5  — Підключити електроприлад");
        System.out.println("6  — Відключити електроприлад");
        System.out.println("7  — Обчислити загальну потужність");
        System.out.println("8  — Сортувати за потужністю");
        System.out.println("9  — Знайти електроприлади");
        System.out.println("10 — Зберегти дані у файл");
        System.out.println("11 — Завантажити дані з файлу");
        System.out.println("12 — Показати довідку");
        System.out.println("0  — Вийти з програми");
    }
}