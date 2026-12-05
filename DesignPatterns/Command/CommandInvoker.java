class CommandInvoker {

    public void executeCommand(Command command) {
        command.execute();
    }
}
// The Invoker knows only about the Command interface.