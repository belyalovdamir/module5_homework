package singleton;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ConfigurationManager {
    private static volatile ConfigurationManager instance;
    private final Map<String,String> settings=new ConcurrentHashMap<>();

    private ConfigurationManager(){}

    public static ConfigurationManager getInstance(){
        if(instance==null){
            synchronized(ConfigurationManager.class){
                if(instance==null){
                    instance=new ConfigurationManager();
                }
            }
        }
        return instance;
    }

    public void setSetting(String key,String value){
        settings.put(key,value);
    }

    public String getSetting(String key){
        String value=settings.get(key);
        if(value==null)throw new RuntimeException("((Настройка не найдена))");
        return value;
    }

    public void saveToFile(String path){
        List<String> lines=new ArrayList<>();
        for(Map.Entry<String,String> e:settings.entrySet()){
            lines.add(e.getKey()+"="+e.getValue());
        }
        try{
            Files.write(Paths.get(path),lines,StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING);
        }catch(IOException e){
            throw new RuntimeException("((Не получилось сохранить файл))");
        }
    }

    public void loadFromFile(String path){
        Path p=Paths.get(path);
        if(!Files.exists(p))throw new RuntimeException("((Файл не найден))");
        try{
            List<String> lines=Files.readAllLines(p);
            settings.clear();
            for(String line:lines){
                String[] parts=line.split("=",2);
                if(parts.length==2)settings.put(parts[0],parts[1]);
            }
        }catch(IOException e){
            throw new RuntimeException("((Не получилось загрузить файл))");
        }
    }
}