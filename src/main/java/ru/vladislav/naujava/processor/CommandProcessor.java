package ru.vladislav.naujava.processor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.vladislav.naujava.entity.Person;
import ru.vladislav.naujava.service.PersonService;

@Component
public class CommandProcessor {

    private final PersonService personService;

    @Autowired
    public CommandProcessor(PersonService personService) {
        this.personService = personService;
    }

    public void processCommand(String input) {
        String[] cmd = input.trim().split("\\s+");

        if (cmd.length == 0) {
            System.out.println("Введите команду");
            return;
        }

        try {
            switch (cmd[0].toLowerCase()) {
                case "create" -> handleCreate(cmd);
                case "read" -> handleRead(cmd);
                case "update-phone" -> handleUpdatePhone(cmd);
                case "update-address" -> handleUpdateAddress(cmd);
                case "delete" -> handleDelete(cmd);
                case "help" -> showHelp();
                default -> System.out.println("Неизвестная команда: " + cmd[0] + ". Введите 'help' для списка команд.");
            }
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void handleCreate(String[] cmd) {
        if (cmd.length < 5) {
            System.out.println("Использование: create <id> <ФИО> <телефон> <адрес>");
            return;
        }

        Long id = Long.valueOf(cmd[1]);
        String name;
        String phone;
        String address;

        if (cmd.length >= 7) {
            name = cmd[2] + " " + cmd[3] + " " + cmd[4];
            phone = cmd[5];
            StringBuilder addressBuilder = new StringBuilder();
            for (int i = 6; i < cmd.length; i++) {
                addressBuilder.append(cmd[i]);
                if (i < cmd.length - 1) {
                    addressBuilder.append(" ");
                }
            }
            address = addressBuilder.toString();
        } else if (cmd.length >= 6) {
            name = cmd[2] + " " + cmd[3];
            phone = cmd[4];
            StringBuilder addressBuilder = new StringBuilder();
            for (int i = 5; i < cmd.length; i++) {
                addressBuilder.append(cmd[i]);
                if (i < cmd.length - 1) {
                    addressBuilder.append(" ");
                }
            }
            address = addressBuilder.toString();
        } else {
            name = cmd[2];
            phone = cmd[3];
            address = cmd[4];
        }

        personService.createPerson(id, name, phone, address);
        System.out.println("Человек успешно создан!");
    }

    private void handleRead(String[] cmd) {
        if (cmd.length < 2) {
            System.out.println("Использование: read <id>");
            return;
        }

        Long id = Long.valueOf(cmd[1]);
        Person person = personService.findById(id);

        if (person != null) {
            System.out.println("Найден человек:");
            System.out.println("ID: " + person.getId());
            System.out.println("ФИО: " + person.getName());
            System.out.println("Телефон: " + person.getPhone());
            System.out.println("Адрес: " + person.getAddress());
        } else {
            System.out.println("Человек с ID " + id + " не найден");
        }
    }

    private void handleUpdatePhone(String[] cmd) {
        if (cmd.length < 3) {
            System.out.println("Использование: update-phone <id> <новый_телефон>");
            return;
        }

        Long id = Long.valueOf(cmd[1]);
        String newPhone = cmd[2];

        personService.updatePhone(id, newPhone);
        System.out.println("Телефон успешно обновлен!");
    }

    private void handleUpdateAddress(String[] cmd) {
        if (cmd.length < 3) {
            System.out.println("Использование: update-address <id> <новый_адрес>");
            return;
        }

        Long id = Long.valueOf(cmd[1]);
        StringBuilder newAddress = new StringBuilder();
        for (int i = 2; i < cmd.length; i++) {
            newAddress.append(cmd[i]);
            if (i < cmd.length - 1) {
                newAddress.append(" ");
            }
        }

        personService.updateAddress(id, newAddress.toString());
        System.out.println("Адрес успешно обновлен!");
    }

    private void handleDelete(String[] cmd) {
        if (cmd.length < 2) {
            System.out.println("Использование: delete <id>");
            return;
        }

        Long id = Long.valueOf(cmd[1]);
        personService.deleteById(id);
        System.out.println("Человек успешно удален!");
    }

    private void showHelp() {
        System.out.println("Доступные команды:");
        System.out.println("  create <id> <ФИО> <телефон> <адрес>");
        System.out.println("  read <id>                              - Найти человека по ID");
        System.out.println("  update-phone <id> <новый телефон>      - Обновить телефон");
        System.out.println("  update-address <id> <новый адрес>      - Обновить адрес");
        System.out.println("  delete <id>                            - Удалить человека");
        System.out.println("  help                                   - Показать эту справку");
        System.out.println("  exit                                   - Выйти из программы");
        System.out.println(" ");
        System.out.println("Пример: create 1 Иванов Иван Иванович +79123456789 ул.Ленина д.1 кв.5");
    }
}
