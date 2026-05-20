import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class Main{
    public static void main(String[] args){
        Class<?> cls=Student.class;
        System.out.println("nume clasa: "+cls.getName());
        System.out.println("simple name: "+cls.getSimpleName());
        System.out.println("package: "+cls.getPackageName());
        System.out.println("superclass: "+cls.getSuperclass().getName());
        System.out.println("interfete: ");
        for(var i:cls.getInterfaces())
        {
            System.out.println(i.getName());
        }

        Field[] fields=cls.getDeclaredFields();
        System.out.println("fields: ");
        for(var f:fields)
        {
            System.out.println("name: "+f.getName()+", type: "+f.getType()+", modifiers: "+ Modifier.toString(f.getModifiers()));

        }

        Method[] methods=cls.getDeclaredMethods();
        System.out.println("methods: ");
        for(var m: methods)
        {
            System.out.println("name: "+m.getName()+", return type: "+m.getReturnType()+", modifiers: "+Modifier.toString(m.getModifiers()));

            for(var p:m.getParameters())
            {
                System.out.println(p.getType());
            }
            System.out.println();

        }

        try {
            Object obj=cls.getDeclaredConstructor().newInstance();
            System.out.println(obj);
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        try {
            Object obj=cls.getDeclaredConstructor().newInstance();
            Method method=cls.getDeclaredMethod("afisare");
            method.invoke(obj);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

        try {
            Object obj= cls.getDeclaredConstructor().newInstance();
            Field field=cls.getDeclaredField("name");
            field.setAccessible(true);
            field.set(obj,"ana");
            System.out.println(field.get(obj));
            System.out.println(obj);

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

        try {
            Object obj= cls.getDeclaredConstructor().newInstance();
            Method method=cls.getDeclaredMethod("privateMethod");
            method.setAccessible(true);
            method.invoke(obj);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

        try {
            Object s1= cls.getDeclaredConstructor().newInstance();
            Object s2=cls.getDeclaredConstructor(String.class).newInstance("ana");
            Object s3=cls.getDeclaredConstructor(String.class, int.class).newInstance("maria", 20);
            System.out.println(s1);
            System.out.println(s2);
            System.out.println(s3);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

        Student s=new Student("ana", 20);
        //inspect(s);
        System.out.println(ToJson(s));

        Object obj=fromCSV("ana,20");
        System.out.println(obj);


    }
    public static void inspect(Object obj){
        Class<?> cls=obj.getClass();
        Field[] fields=cls.getDeclaredFields();
        System.out.println("inspecting object: "+cls.getSimpleName());
        for(var f:fields)
        {
            try {
                f.setAccessible(true);
                System.out.println(f.getName()+" = "+f.get(obj));

            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
        }
    }
    public static String ToJson(Object obj){
        StringBuilder json=new StringBuilder("{");
        Class<?> cls=obj.getClass();
        Field[] fields= cls.getDeclaredFields();
        for(int i=0;i<fields.length;i++)
        {
            try {
                fields[i].setAccessible(true);
                json.append("\"").append(fields[i].getName()).append("\":");
                Object value=fields[i].get(obj);
                if(value instanceof String)
                {
                    json.append("\"").append(value).append("\"");
                }
                else {
                    json.append(value);
                }
                if(i<fields.length-1)
                {
                    json.append(",");
                }
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
        }
        json.append("}");
        return json.toString();
    }
    public static Object fromCSV(String csv){
        try {
            String[] values=csv.split(",");
            Student s=new Student();
            Class<?> cls=s.getClass();
            Field[] fields=cls.getDeclaredFields();
            for(int i=0;i<fields.length;i++)
            {
                fields[i].setAccessible(true);
                if(fields[i].getType()==String.class)
                {
                    fields[i].set(s, values[i]);
                }
                else if(fields[i].getType()==int.class)
                {
                    fields[i].set(s,Integer.parseInt(values[i]));
                }
            }
            return s;
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return null;
    }
}