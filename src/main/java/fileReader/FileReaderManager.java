package fileReader;

public class FileReaderManager {
    private static FileReaderManager fileReaderManager;
    private PropertyFileReader propertyFileReader;
    private ExcelFileReader excelFileReader;

    private FileReaderManager(){}

    public static FileReaderManager getFileReaderManager(){
        if(fileReaderManager==null){
            fileReaderManager = new FileReaderManager();
        }
        return fileReaderManager;
    }

    public PropertyFileReader getPropertyFileReader(){
        if(propertyFileReader==null){
            propertyFileReader = new PropertyFileReader();
        }
        return propertyFileReader;
    }

    public ExcelFileReader getExcelFileReader(){
        if(excelFileReader==null){
            excelFileReader = new ExcelFileReader();
        }
        return excelFileReader;
    }
}
