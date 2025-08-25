<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01//EN" "http://www.w3.org/TR/html4/strict.dtd">
<html>
<head>
  <meta http-equiv="Content-Type" content="text/html; charset=utf-8">
  <meta http-equiv="Content-Style-Type" content="text/css">
  <title></title>
  <meta name="Generator" content="Cocoa HTML Writer">
  <meta name="CocoaVersion" content="2575.6">
  <style type="text/css">
    p.p1 {margin: 0.0px 0.0px 0.0px 0.0px; font: 12.0px Helvetica}
    p.p2 {margin: 0.0px 0.0px 0.0px 0.0px; font: 12.0px Helvetica; min-height: 14.0px}
  </style>
</head>
<body>
<p class="p1"># CS 320 Project One</p>
<p class="p2"><br></p>
<p class="p1">## Overview</p>
<p class="p1">This project combines the work completed in Modules Three, Four, and Five into one final submission. <span class="Apple-converted-space"> </span></p>
<p class="p1">It contains the **ContactService**, **TaskService**, and **AppointmentService** implementations along with their respective JUnit test suites.</p>
<p class="p2"><br></p>
<p class="p1">## Folder Structure</p>
<p class="p1">- **ContactServiceProject/**</p>
<p class="p1"><span class="Apple-converted-space">  </span>- `Contact.java` – Contact object with validation rules.</p>
<p class="p1"><span class="Apple-converted-space">  </span>- `ContactService.java` – Manages adding, deleting, and updating Contact objects.</p>
<p class="p1"><span class="Apple-converted-space">  </span>- `ContactTest.java` – Unit tests for the Contact class.</p>
<p class="p1"><span class="Apple-converted-space">  </span>- `ContactServiceTest.java` – Unit tests for the ContactService class.</p>
<p class="p2"><br></p>
<p class="p1">- **TaskService/**</p>
<p class="p1"><span class="Apple-converted-space">  </span>- `Task.java` – Task object with validation rules.</p>
<p class="p1"><span class="Apple-converted-space">  </span>- `TaskService.java` – Manages adding, deleting, and updating Task objects.</p>
<p class="p1"><span class="Apple-converted-space">  </span>- `TaskTest.java` – Unit tests for the Task class.</p>
<p class="p1"><span class="Apple-converted-space">  </span>- `TaskServiceTest.java` – Unit tests for the TaskService class.</p>
<p class="p2"><br></p>
<p class="p1">- **AppointmentService/**</p>
<p class="p1"><span class="Apple-converted-space">  </span>- `Appointment.java` – Appointment object with validation rules.</p>
<p class="p1"><span class="Apple-converted-space">  </span>- `AppointmentService.java` – Manages adding and deleting Appointment objects.</p>
<p class="p1"><span class="Apple-converted-space">  </span>- `AppointmentTest.java` – Unit tests for the Appointment class.</p>
<p class="p1"><span class="Apple-converted-space">  </span>- `AppointmentServiceTest.java` – Unit tests for the AppointmentService class.</p>
<p class="p2"><br></p>
<p class="p1">## Testing</p>
<p class="p1">Each service has been tested using **JUnit 5** to verify:</p>
<p class="p1">- Compliance with all rubric requirements.</p>
<p class="p1">- Correct handling of valid and invalid data.</p>
<p class="p1">- Proper add, delete, and update functionality.</p>
<p class="p2"><br></p>
<p class="p1">All tests pass successfully, and overall code coverage is **80%+** for all classes.</p>
<p class="p2"><br></p>
<p class="p1">## How to Run Tests</p>
<p class="p1">1. Navigate into each service folder.</p>
<p class="p1">2. Compile:</p>
<p class="p1"><span class="Apple-converted-space">   </span>```bash</p>
<p class="p1"><span class="Apple-converted-space">   </span>javac -cp ".:lib/junit-platform-console-standalone-1.10.0.jar" *.java</p>
</body>
</html>
