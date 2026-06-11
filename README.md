# HelloSpringBoot

## Environment

Since SB 3.0, Spring Boot uses Spring 6 and Jakarta EE 10.  
Since SB 4.0, Spring Boot uses Spring 7 and Jakarta EE 11.

This project is built on SB 4, so in theory it targets Jakarta EE 11, and therefore Tomcat 11. However seems to be working fin on both Tomcat 10 and 11.

JDK 17 is the minimum required Java version.

## Running

The application is best run on Tomcat 11. No special settings should be required, but you can add `-Xms1G -Xmx2G`.

**Resource refresh**. Unfortunately, refreshing resources may require restarting the project (`F6` in NetBeans). This applies to both templates and CSS.

TODO: Automatic refresh could be investigated further. Simply adding `spring-boot-devtools` does not seem to have any noticeable effect:

- https://docs.spring.io/spring-boot/how-to/hotswapping.html#page-title  
- https://docs.spring.io/spring-boot/reference/using/devtools.html
