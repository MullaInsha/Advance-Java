<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Details</title>
</head>
<body>
    <h2>Edit Your Details</h2>
    <form action="edit" method="post">
        <label for="edit_name">Name:</label>
        <input type="text" id="edit_name" name="edit_name" ><br><br>

        <label for="edit_email">Email:</label>
        <input type="email" id="edit_email" name="edit_email" ><br><br>

        <label for="edit_phone">Phone:</label>
        <input type="text" id="edit_phone" name="edit_phone" ><br><br>
        
         <label for="edit_pass">Password:</label>
        <input type="text" id="edit_pass" name="edit_pass" ><br><br>

        <input type="submit" value="Update Details">
    </form>
</body>
</html>
