# Eclipse设置

[【软件使用】蓝桥杯eclipse的自动补全自动导包设置、快捷键及简单调试等_eclipse自动补全设置-CSDN博客](https://blog.csdn.net/HL_5461/article/details/137461069)

# 输入输出

## BufferedReader输入

```java
BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
```

常用方法：

| 方法                                  | 描述                        |
| ------------------------------------- | --------------------------- |
| int read()                            | 读取单个字符.可读入空格回车 |
| int read(char[] cbuf,int off,int len) | 将字符读入数组的指定位置    |
| int read(char[] cbuf)                 | 读入字符数组                |
| String readLine()                     | 读入一行数据.可读入空格     |

需要注意的是 ==在windows中按一下回车键 一共有两个字符 “\n\r” 而read()只能读取一个字符，所以如要要用read来达到吸收回车的目的，需要用两个read()==; 如果用readLine()的话会将"\n\r"全部吸收 ， 所以==只需要一个readLine()来吸收回车==。

以下是在Mac环境下，所以没有回车，只有换行。

```java
public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader cin = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter cout = new BufferedWriter(new OutputStreamWriter(System.out));
        int b = cin.read();   // read()只读取一个字符
        int c = cin.read();   // 吸收 \n
        int x = cin.read();
        String d = cin.readLine();
        cout.write("\n");
        cout.write(b + "\n");
        cout.write(c + "\n");
        cout.write(x + "\n");
        cout.write(d + "\n");
        cout.flush();
    }
}

//输入
1
ABC DEF

//输出
49
10
65
BC DEF
```

## PrintWriter输出

```java
PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
```

```java
//所需包
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
// 输出分为两步：
// 1、先通过print()或println()方法把需要输出的内容放入缓冲区，
// 2、然后通过flush()将缓冲区的内容输出到控制台   
public static void main(String[] args) {
        /* 下面这是IO流包装，直接套用就好*/
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
            out.println("Greater than");/*输出内容*/
            out.println("Less than");
            out.println("Equal");
        //out.flush();/*刷新输出缓冲区，把缓冲区的内容输出到控制台。可以自行尝试把这句代码写上和注释掉查看效果。*/
    	out.close();
    }
```

## StreamTokenizer

用于将输入流（如文件或字符串）分解为词法单元（tokens）。它可以识别不同类型的词法单元，如数字、字符串、标识符、运算符等，并将它们以相应的类型进行分类。在处理文本文件或解析简单的文本格式时，StreamTokenizer非常有用‌。

```java
    StreamTokenizer st =new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in))); 

    st.nextToken(); // 获取下一组标记   默认是按照空格分割的   回车，tab是结束符 
    int i=(int) st.nval;     //st.navl默认解析出的格式是double

    st.nextToken();     
    double j=st.nval; 

    st.nextToken();     
    String s=st.sval;
```

多组输入

```java
public class Main {
    public static void main(String[] args) throws IOException {

        StreamTokenizer in = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));
        //PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
        int a, b;
        while(in.nextToken() != StreamTokenizer.TT_EOF)  // 表示读到了文件末尾
        {
            a = (int)in.nval;
            in.nextToken();
            b = (int)in.nval;
            //out.println(a + b);
            System.out.println("a + b = "+(a+b));
        }
        //out.flush();
    }

}
```

## 总

```java
	BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StreamTokenizer in = new StreamTokenizer(br);
    PrintWriter out = new PrintWriter(System.out);

    while(in.nextToken() != StreamTokenizer.TT_EOF)  // 表示读到了文件末尾
    {
       // st.nextToken(); while中已经获取
        int i=(int) st.nval;     //st.navl默认解析出的格式是double

        st.nextToken();     
        double j=st.nval; 

        st.nextToken();     
        String s=st.sval;
    }

    br.close();
    out.close();
```



# Scanner

- ==nextInt()==;后面的换行符需要用nextLine()吃掉





# Arrays

## 指定排序规则

```java
Arrays.sort(arr, (a,b) -> a[1]-b[1]);
```



## 对字符串数组进行排序

```java
Arrays.sort(s, (o1, o2) -> (o1 + o2).compareTo(o2 + o1));
```

- 使用 `Arrays.sort` 方法对字符串数组 `s` 进行排序。

- 排序的规则是通过一个自定义的比较器来定义的

  ```java
  (o1, o2) -> (o1 + o2).compareTo(o2 + o1)
  ```

  - `o1 + o2` 表示将字符串 `o1` 和 `o2` 拼接在一起。
  - `o2 + o1` 表示将字符串 `o2` 和 `o1` 拼接在一起。
  - `compareTo` 方法用于比较两个字符串的字典顺序。
  - 这个比较器的逻辑是：如果 `o1 + o2` 小于 `o2 + o1`，则 `o1` 应该排在 `o2` 前面，否则 `o2` 应该排在 `o1` 前面。

- 这种排序方式通常用于将一组字符串==拼接成一个最小的可能字符串==。

## 填充数组

```java
Arrays.fill(arr,0,m,0);//填充 arr的 [0,m)位置为 0
```





# Collections

集合排序

# List

集合中取出的元素(对象)比较内容用equals()而非==

# Integer

==`Integer.toString(i, radix) `将 i 转成 radix 进制==

十进制转二进制

```java
int decimal = 10;
String binary = Integer.toBinaryString(decimal);//转二进制
System.out.println(binary); // 输出: 1010
```

十进制转十六进制

```java
int decimal = 10;
String hex = Integer.toHexString(decimal);//转十六进制
System.out.println(hex); // 输出: a
```

==`Integer.parsInt(s, radix) `将 radix 进制 s 转成 十 进制==

转十进制

```java
String binary = "1010";
int decimal = Integer.parseInt(binary, 2);//二进制转十进制
System.out.println(decimal); // 输出: 10
String octal = "12";
int decimal = Integer.parseInt(octal, 8);//八进制转十进制
System.out.println(decimal); // 输出: 10
String hex = "a";
int decimal = Integer.parseInt(hex, 16);//十六进制转十进制
System.out.println(decimal); // 输出: 10
```

1. ==**`remove(int index)`**：根据索引移除元素。==
2. ==**`remove(Object o)`**：根据对象移除元素。==

当你使用 `remove(temp)` 时，Java 会根据 `temp` 的类型选择调用哪个方法。如果 `temp` 是 `int` 类型，Java 会调用 `remove(int index)`，这会导致错误的结果，因为 `temp` 被解释为索引而不是要移除的元素。

# BigInteger

 * public ==BigInteger(String val) 构造==
 * public BigInteger ==add(BigInteger val)==:==加==
 * public BigInteger ==subtract(BigInteger val):减==
 * public BigInteger ==multiply(BigInteger val):乘==
 * public BigInteger ==divide(BigInteger val):除==
 * public BigInteger[] divideAndRemainder(BingInteger val):返回商和余数的数组
 * public BigInteger ==pow(int exponent)指数运算==
 * public BigInteger ==remainder(BigInteger val)取余==

```java
public class BigIntegerDemo {
	public static void main(String[] args) {
		BigInteger bi1 = new BigInteger("999");
		BigInteger bi2 = new BigInteger("50");
		//public BigInteger add(BigInteger val):加
		System.out.println("add:"+bi1.add(bi2));
		//public BigInteger subtract(BigInteger val):减
		System.out.println("subtract:"+bi1.subtract(bi2));
		//public BigInteger multiply(BigInteger val):乘
		System.out.println("multiply:"+bi1.multiply(bi2));
		//public BigInteger divide(BigInteger val):除
		System.out.println("divide:"+bi1.divide(bi2));
		
		//public BigInteger[] divideAndRemainder(BingInteger val):返回商和余数的数组
		BigInteger[] bis = bi1.divideAndRemainder(bi2);
		System.out.println("divideAndRemainder:"+Arrays.toString(bis));
		System.out.println("商:"+bis[0]);
		System.out.println("余数:"+bis[1]);
	}
}
```

# String

- <img src="C:\Users\aaa\Desktop\蓝桥杯笔记\pics\QQ20250220-210212.png" style="zoom: 50%;" />
- char ==charAt(int index)==
- char[] ==toCharArray(String str)==
- boolean isEmpty()
- boolean equals(Object obj)
- String ==substrin==g(int beginIndex,int endIndex) <u>左闭右开</u>
- String[] ==split(String regex)==  regex是正则表达式，用于指定分隔符
- String ==replace==(CharSequence target, CharSequence replacement)

```java
public class Main{
	public static void main(String[] args) {
		String n = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ"; // 加密前的 // v
		String m = "yxmdacikntjhqlgoufszpwbrevYXMDACIKNTJHQLGOUFSZPWBREV"; // 加密后的 // k
		String x = "EaFnjISplhFviDhwFbEjRjfIBBkRyY"; //需要求的
        String y="";//存储加密之前的字符串
        HashMap<String,String> map=new HashMap<>();
        for(int i=0;i<m.length();i++) {
            //key：加密之后的     value：加密之前的
        	map.put(String.valueOf(m.charAt(i)), String.valueOf(n.charAt(i)));
        }
        for(int j=0;j<x.length();j++) {
        	String s=map.get(String.valueOf(x.charAt(j)));
        	y+=s;
        }
        System.out.println(y);
	}
}
```

# StringBuider StringBuffer

StringBuilder和StringBuffer都提供了<code>reverse()</code>方法，可以直接用于字符串的反转。由于StringBuilder是非线程安全的，而StringBuffer是线程安全的，因此在单线程环境下推荐使用StringBuilder以提高性能。







# 正则表达式





# HashMap

- public ==V get(Object key)  根据键得到值==

- `map.computeIfAbsent(x, k -> new ArrayList<>()).add(i);`
  1. **`map.computeIfAbsent(x, k -> new ArrayList<>())`**：
     - ==检查 `Map` 中是否存在键 `x`。==
     - ==如果存在，则返回与 `x` 关联的值（一个 `List<Integer>`）。==
     - ==如果不存在，则调用 `k -> new ArrayList<>()` 创建一个新的 `ArrayList`==，并将其插入到 `Map` 中，键为 `x`，值为这个新创建的 `ArrayList`。
  2. **`.add(i)`**：



`Map.getOrDefault(Object key, V defaultValue)`方法的参数包括：

- `key`：要查找的键。
- `defaultValue`：如果键不存在时返回的默认值。









# 日期

## Calendar

由于`Calendar`类是抽象的，不能直接实例化，通常通过调用其==静态方法`getInstance()`==来获取一个实例，该方法会根据当前时区和地区返回适当的实现类的实例，通常是`GregorianCalendar`。

- `get(int field)`：返回给定日历字段的值，如`YEAR`、`MONTH`、`DATE`等。
- `set(int field, int value)`：将给定的日历字段设置为给定值，如设置年份、月份、日期等。
- `add(int field, int amount)`：在指定的日历字段上增加或减少指定的数量，如增加一天、减少一个月等。
- `getTime()`：返回一个`Date`对象，表示此`Calendar`对象所表示的时间。

`Calendar.YEAR`表示==年==份，`Calendar.MONTH`表示==月==份（从==0开始==，0表示一月），`Calendar.DAY_OF_MONTH`表示一个月中的第几==天==

使用`get`方法获取Calendar.DAY_OF_WEEK==星期几==时，需要注意其返回值，==周日是1，周一是2==，以此类推。
通过`Calendar`类，可以方便地进行日期和时间的操作，如计算日期差异、添加或减去时间单位等，是Java中处理日期和时间的重要工具。

以下是一个简单的示例，展示了如何使用`Calendar`类获取当前日期和时间，并进行格式化：
```java
public static void main(String[] args) throws Exception {
    Calendar calendar = Calendar.getInstance(); // 获取对象实例
    calendar.set(calendar.get(Calendar.YEAR), 8, 1); // 通过9月计算8月最后一天
	calendar.add(Calendar.DATE, -1); // 9月的第一天减1
    System.out.println(String.format("当前的日期时间格式：%s-%s-%s %s:%s:%s",
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH) + 1,
        calendar.get(Calendar.DAY_OF_MONTH),
        calendar.get(Calendar.HOUR_OF_DAY),
        calendar.get(Calendar.MINUTE),
        calendar.get(Calendar.SECOND)));
}
```

##  SimpleDateFormat

```java
public static void main(String[] args) {
		Calendar calendar = Calendar.getInstance();
		calendar.set(2014, 10, 9);
		calendar.add(calendar.DATE, 1000);
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		System.out.println(sdf.format(calendar.getTime()));
	}
```



# Math

## 开根号

Math.sqrt

## 取整函数

### Math.round
- ==四舍五入==取整。
    - `Math.round(5.4);` 输出结果为 5。
    - `Math.round(5.5);` 输出结果为 6。
    - `Math.round(-5.4);` 输出结果为 -5。
    - `Math.round(-5.5);` 输出结果为 -5。
### Math.ceil
- 向上取整，返回==大于或等于==参数的最小整数。
    - `Math.ceil(11.4);` 输出结果为 12.0。
    - `Math.ceil(11.5);` 输出结果为 12.0。
    - `Math.ceil(-11.4);` 输出结果为 -11.0。
    - `Math.ceil(-11.5);` 输出结果为 -11.0。
### Math.floor
- 向下取整，返回==小于或等于==参数的最大整数。
    - `Math.floor(11.4);` 输出结果为 11.0。
    - `Math.floor(11.5);` 输出结果为 11.0。
    - `Math.floor(-11.4);` 输出结果为 -12.0。
    - `Math.floor(-11.5);` 输出结果为 -12.0。
### Math.rint
- 返回==最接近==参数的整数值，如果有两个同样接近的整数，则结果取偶数。
    - `Math.rint(2.499);` 输出结果为 2。
    - `Math.rint(2.501);` 输出结果为 3。
    - `Math.rint(-3.33);` 输出结果为 -3。
    - `Math.rint(-6.88);` 输出结果为 -7。

# System

```java
public static void arraycopy(Object src, int srcPos, Object dest, int destPos, int length)
```

**参数说明**：

1. **`src`**: 源数组，即要从哪个数组拷贝数据。在这里是 `backup[i]`。
2. **`srcPos`**: 源数组的起始位置，即从源数组的哪个索引开始拷贝。在这里是 `0`，表示从源数组的第一个元素开始拷贝。
3. **`dest`**: 目标数组，即要将数据拷贝到哪个数组。在这里是 `g[i]`。
4. **`destPos`**: 目标数组的起始位置，即从目标数组的哪个索引开始写入数据。在这里是 `0`，表示从目标数组的第一个元素开始写入。
5. **`length`**: 要拷贝的元素数量。在这里是 `4`，表示拷贝 4 个元素。

**具体作用**：

==`System.arraycopy(backup[i], 0, g[i], 0, 4);`== 的作用是将 `backup[i]` 数组的前 4 个元素复制到 `g[i]` 数组的前 4 个位置。

**注意事项**：

1. **数组长度**：确保源数组和目标数组的长度足够，否则会抛出 `ArrayIndexOutOfBoundsException`。

2. **对象数组**：如果拷贝的是对象数组（如 `String[]`），==拷贝的是引用而不是对象本身==。

# Stream

对集合进行处理，将集合中的每个对象的 `id` 提取出来，并收集到一个新的 `List` 中。

---

### 代码片段
```java
dbMaterials.stream().map(WmMaterial::getId).collect(Collectors.toList());
```

---

### 1. **`dbMaterials.stream()`**
- **`dbMaterials`**：假设这是一个 `List<WmMaterial>` 类型的集合，包含了多个 `WmMaterial` 对象。
- **`stream()`**：将集合转换为一个 **Stream** 流。Stream 是 Java 8 引入的用于处理集合数据的 API，支持链式操作。

---

### 2. **`map(WmMaterial::getId)`**
- **`map`**：Stream 的中间操作，用于将流中的每个元素映射为另一个值。
- **`WmMaterial::getId`**：这是一个 **方法引用**，表示调用 `WmMaterial` 对象的 `getId()` 方法，提取其 `id` 值。
  - 等价于 Lambda 表达式：`wmMaterial -> wmMaterial.getId()`。

这段代码的作用是：将 `dbMaterials` 流中的每个 `WmMaterial` 对象映射为其 `id` 值。

---

### 3. **`collect(Collectors.toList())`**
- **`collect`**：Stream 的终止操作，用于将流中的元素收集到一个结果容器中。
- **`Collectors.toList()`**：`Collectors` 工具类提供的静态方法，用于将流中的元素收集到一个 `List` 集合中。

这段代码的作用是：将映射后的 `id` 值收集到一个新的 `List` 集合中。

---

### 4. **整体含义**
这段代码的作用是：从 `dbMaterials` 集合中提取每个 `WmMaterial` 对象的 `id` 值，并将这些 `id` 值收集到一个新的 `List` 中。

---

### 5. **示例**
假设 `dbMaterials` 集合包含以下数据：
```java
List<WmMaterial> dbMaterials = Arrays.asList(
    new WmMaterial(1, "Material1"),
    new WmMaterial(2, "Material2"),
    new WmMaterial(3, "Material3")
);
```

执行代码后，结果将是：
```java
List<Integer> idList = dbMaterials.stream()
    .map(WmMaterial::getId)
    .collect(Collectors.toList());
// idList = [1, 2, 3]
```

---

### 6. **扩展：其他 Stream 操作**
Stream API 提供了丰富的操作方法，例如：
- **`filter`**：过滤符合条件的元素。
  ```java
  dbMaterials.stream()
      .filter(wmMaterial -> wmMaterial.getId() > 1)
      .collect(Collectors.toList());
  ```
- **`sorted`**：对元素进行排序。
  ```java
  dbMaterials.stream()
      .sorted(Comparator.comparing(WmMaterial::getId))
      .collect(Collectors.toList());
  ```
- **`distinct`**：去重。
  ```java
  dbMaterials.stream()
      .map(WmMaterial::getId)
      .distinct()
      .collect(Collectors.toList());
  ```

# &

## 判断奇偶

```java
if ((num & 1) == 0) {
    // 偶数
} else {
    // 奇数
}
```

