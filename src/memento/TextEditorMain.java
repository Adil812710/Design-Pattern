package memento;

public class TextEditorMain {
    public static void main(String[] args) {
        TextEditor textEditor = new TextEditor();
        CareTaker careTaker = new CareTaker();

        textEditor.write("A");
        careTaker.saveState(textEditor);
        textEditor.write("B");
        careTaker.saveState(textEditor);

        careTaker.undo(textEditor);
        System.out.println(textEditor.getContent());


    }
}
