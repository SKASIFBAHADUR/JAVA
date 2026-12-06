# There are three types of class loaders 

Bootstrap ClassLoader        (loads core Java: java.lang, java.util)
▲
│  parent
Extension/Platform ClassLoader  (loads ext libraries)
▲
│  parent
Application ClassLoader      (loads YOUR classes from classpath)

# Bootstrap ClassLoader
Bootstrap classloader loads the classes which are provided by java itself
it loads core classes such as  (java.lang.String, java.util.List)
bootsrap classloader was written in c/c++

# Extension classloader /platform classloader  
extension classloader load the classes from lib/external folder 
it loads external classes such as the spring framework, any github repo provided by developer, 
anything which are not part of java libraries and the developer code was loaded by extension class loader
its parent class loader is bootstap classloader
it was also written in c/c++

# Application classloader
application classloader loads the classes which are created by developer and available in classpath 
its parent classloader is extension / platform classloader


# Parent Delegation Model

The Parent Delegation Model follows a parent-first approach when loading classes.

When a class needs to be loaded, the request is generally initiated through the appropriate classloader.

1. The Application ClassLoader receives the request to load a class.
2. Instead of immediately attempting to load the class, the Application ClassLoader delegates the request to its parent, the Platform ClassLoader.
3. The Platform ClassLoader delegates the request to its parent, the Bootstrap ClassLoader.
4. The Bootstrap ClassLoader receives the request and attempts to load the class, typically from the core Java runtime classes.
5. If the Bootstrap ClassLoader cannot find or load the requested class, the request returns to the Platform ClassLoader.
6. The Platform ClassLoader then attempts to load the class from its designated locations, including platform-related libraries.
7. If the Platform ClassLoader cannot find or load the class, the request returns to the Application ClassLoader.
8. Finally, the Application ClassLoader attempts to load the class from the application's classpath or module path.

**Important Notes:**

- Delegation travels from child to parent.
- If a parent cannot load the requested class, the request returns to its immediate child.
- Each classloader attempts to load the class only after its parent has failed to load it.
- If no classloader can load the requested class, class loading fails.
- Java 8 used Extension ClassLoader; Java 9 onwards uses Platform ClassLoader.

#  ClassNotFoundException
after following the parent delegation model and the control comes to application class loader and 
if application class loader annot find or load the requested class then ClassNotFoundException exception occurs. 