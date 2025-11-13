package CommandPattern;


import java.awt.*;

class TextEditor{
    public void boldText(){
        System.out.println("Bold Text");
    }
    public void italicText(){
        System.out.println("Italic Text");
    }

//    public void obfuscatedText(){
//        System.out.println("Obfuscated Text");
//        // shit!! learned about this today
//        // crazy thing to know they have a competition for this ioccc
//        //The International Obfuscated C Code Contest
//    }
}


//ui button
class BoldButton  {
    private TextEditor textEditor;
    public BoldButton(TextEditor textEditor) {
        this.textEditor = textEditor;
    }
    public void click(){
        textEditor.boldText();
    }
}
class ItalicButton  {
    private TextEditor textEditor;
    public ItalicButton(TextEditor textEditor) {
        this.textEditor = textEditor;
    }
    public void click(){
        textEditor.italicText();
    }
}


public class WithoutCommandPattern {
    static void main() {
        TextEditor textEditor = new TextEditor();
        BoldButton button = new BoldButton(textEditor);
        button.click();
        ItalicButton italicButton = new ItalicButton(textEditor);
        italicButton.click();

    }
}
