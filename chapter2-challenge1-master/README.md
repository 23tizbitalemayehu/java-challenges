Project Overview

In this project, I created a simple Java Applet called BouncingTextApplet.
The applet animates my name moving across the screen using a thread.
I used init(), start(), stop(), run(), and paint() methods to control the animation.
The text bounces horizontally and resets when it reaches the edge.
I ran the applet using AppletViewer since modern browsers no longer support applets.

Security Restrictions

Java applets run in a sandbox. Two things they cannot do:

Access or modify local files.

Open network connections to random computers.

Modern Replacement

Java applets are now replaced by HTML, CSS, and JavaScript.
For example, a <div> with CSS styling can be moved using setInterval() or requestAnimationFrame() to create a bouncing effect.

Legacy Importance

Even though applets are deprecated, developers should know them because:

Many old systems still have applet code.

Understanding them helps maintain or migrate legacy applications.

Key Concepts Learned

Java Applet structure (Applet class)

Threads and animation using Runnable

Using paint() and Graphics to draw text

Handling deprecated APIs in modern IDEs

Running applets via AppletViewer

Reflection

This project was fun and nostalgic.
It helped me understand how animation works in Java and why applets were replaced.
Working with threads and graphics gave me practical insight into legacy Java programming.
