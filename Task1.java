import java.util.Stack;

interface Command {
    void execute();
    void undo();
}

class Light {
    private boolean isOn = false;

    public void turnOn() {
        isOn = true;
        System.out.println("Свет включен.");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("Свет выключен.");
    }
}

class Door {
    private boolean isOpen = false;

    public void open() {
        isOpen = true;
        System.out.println("Дверь открыта.");
    }

    public void close() {
        isOpen = false;
        System.out.println("Дверь закрыта.");
    }
}

class Thermostat {
    private int temperature = 22;

    public void increaseTemp() {
        temperature++;
        System.out.println("Температура увеличена до " + temperature + "°C");
    }

    public void decreaseTemp() {
        temperature--;
        System.out.println("Температура уменьшена до " + temperature + "°C");
    }
}

class TV {
    private boolean isOn = false;

    public void turnOn() {
        isOn = true;
        System.out.println("Телевизор включен.");
    }

    public void turnOff() {
        isOn = false;
        System.out.println("Телевизор выключен.");
    }
}

class LightOnCommand implements Command {
    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        light.turnOn();
    }

    public void undo() {
        light.turnOff();
    }
}

class LightOffCommand implements Command {
    private Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        light.turnOff();
    }

    public void undo() {
        light.turnOn();
    }
}

class DoorOpenCommand implements Command {
    private Door door;

    public DoorOpenCommand(Door door) {
        this.door = door;
    }

    public void execute() {
        door.open();
    }

    public void undo() {
        door.close();
    }
}

class DoorCloseCommand implements Command {
    private Door door;

    public DoorCloseCommand(Door door) {
        this.door = door;
    }

    public void execute() {
        door.close();
    }

    public void undo() {
        door.open();
    }
}

class IncreaseTempCommand implements Command {
    private Thermostat thermostat;

    public IncreaseTempCommand(Thermostat thermostat) {
        this.thermostat = thermostat;
    }

    public void execute() {
        thermostat.increaseTemp();
    }

    public void undo() {
        thermostat.decreaseTemp();
    }
}

class DecreaseTempCommand implements Command {
    private Thermostat thermostat;

    public DecreaseTempCommand(Thermostat thermostat) {
        this.thermostat = thermostat;
    }

    public void execute() {
        thermostat.decreaseTemp();
    }

    public void undo() {
        thermostat.increaseTemp();
    }
}

class TVOnCommand implements Command {
    private TV tv;

    public TVOnCommand(TV tv) {
        this.tv = tv;
    }

    public void execute() {
        tv.turnOn();
    }

    public void undo() {
        tv.turnOff();
    }
}

class TVOffCommand implements Command {
    private TV tv;

    public TVOffCommand(TV tv) {
        this.tv = tv;
    }

    public void execute() {
        tv.turnOff();
    }

    public void undo() {
        tv.turnOn();
    }
}

class RemoteControl {
    private Stack<Command> history = new Stack<>();

    public void executeCommand(Command command) {
        command.execute();
        history.push(command);
    }

    public void undoLastCommand() {
        if (!history.isEmpty()) {
            Command lastCommand = history.pop();
            System.out.println("Отмена последней команды:");
            lastCommand.undo();
        } else {
            System.out.println("Нет команд для отмены!");
        }
    }
}

public class Task1 {
    public static void main(String[] args) {
        Light light = new Light();
        Door door = new Door();
        Thermostat thermostat = new Thermostat();
        TV tv = new TV();

        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);
        Command doorOpen = new DoorOpenCommand(door);
        Command doorClose = new DoorCloseCommand(door);
        Command tempUp = new IncreaseTempCommand(thermostat);
        Command tempDown = new DecreaseTempCommand(thermostat);
        Command tvOn = new TVOnCommand(tv);
        Command tvOff = new TVOffCommand(tv);

        RemoteControl remote = new RemoteControl();

        remote.executeCommand(lightOn);
        remote.executeCommand(doorOpen);
        remote.executeCommand(tempUp);
        remote.executeCommand(tvOn);

        remote.undoLastCommand();
        remote.undoLastCommand();

        remote.executeCommand(doorClose);
        remote.undoLastCommand();
        remote.undoLastCommand();
    }
}
