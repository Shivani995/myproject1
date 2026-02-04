package solid.lsp.incorrect;

interface Printer {
    void print();
    void scan();
    void fax();
}
class MyPrinter implements Printer{
    @Override
    public void print(){
        System.out.println("Printing the document");
    }
    @Override
    public void scan(){
        System.out.println("scanning the document");
    }
    @Override
    public void fax(){
        System.out.println("Faxing the document");
    }

}
class MyPrinterMain{
    public static void main(String[] args) {
        Printer printer=new MyPrinter();
        printer.fax();
        printer.scan();
        printer.print();
    }
}