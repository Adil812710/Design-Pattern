package memento;

import java.util.Stack;

public class CareTaker {
    private final Stack<EditorMemento> history = new Stack<>();
    public void saveState(TextEditor textEditor) {
        history.push(textEditor.save());
    }
    public void undo(TextEditor editor){
        if(history.empty()) return;     // nothing to undo

        history.pop();                  // remove current state
        if(!history.empty()) {
            editor.restore(history.peek()); // restore previous
        } else {
            editor.restore(new EditorMemento(null)); // or set to empty
        }
    }
    }
