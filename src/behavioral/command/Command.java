package behavioral.command;

interface Command {
    void execute();
    void undo();
}