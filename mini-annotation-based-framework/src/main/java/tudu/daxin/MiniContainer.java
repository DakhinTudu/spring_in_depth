package tudu.daxin;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class MiniContainer {
    private final Map<Class<?>, Object> beans = new ConcurrentHashMap<>();

    public void register(Class<?>... classes) throws Exception{
        for (Class<?> clazz : classes){
            if(clazz.isAnnotationPresent(Component.class)){
                Object instance = clazz.getDeclaredConstructor().newInstance();

                beans.put(clazz, instance);
                System.out.println("Bean registered "+clazz.getSimpleName());
            }
        }

    }

    public <T> T getBean(Class<T> clazz){
        return clazz.cast(beans.get(clazz));
    }
}
