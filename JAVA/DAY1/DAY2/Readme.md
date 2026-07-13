## Variables

variables are containers for storing data values.

### Variables Declaration

In java we declare variables before it's use. To create a variable we mention the type of the value which we are going to store in the particular variable then we put the variable name and at last we optionally assing the value to it.

Syntax:

...

type variableName = value;
...

Example:

...

int a = 50;
String firstname;
...

#### Final variables

if we don't want to overwrite existing values, we use 'final' keyword.

### Identifiers
The general naming rules of variables in java are:
 - Names can contain letters, digits, underscore, and dollar signs
 - Names must begin with a letter
 - Names should start with a lowercase character and cannot contain whitespace.
 - Names can aslo begin with $ and _
 - Names are case sensitive
 - Reserved keywords cannot be used as names

 ## Java Data Types

 - **Primitive Data Type**: It is a type of a variables that is getting stored or the kind of values it store.
     - int (-2147483648 to 2147483647)
     - float (Sufficient for storing 6 to 7 decimal digits)
     - char (ASCII characters)
     - long ( -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807)
     - double (Sufficient for storing 15 to 16 decimal digits)
     - boolean ( true or false)
     - short (-32,768 to 32,767)
     - byte (- 128 to 127)

 - **Non-Primitive Data Type**:
     - String
     - Arrays
     - Classes

   **Once a variables is declared with a type, it cannot change to another type later in the program**


   ## Numbers

   - Integer Type: byte, short, int, long
   - Floating Point Types: float, double

   #### Byte

   - It is a data type that can store numbers from -128 to 127. Thia can be used instead of int or other types to save memory.

   #### Int

   - The int data type can store whole numbers from -2147483648 to 2147483647. In general, and in our tutorial, the int data type is the preferred data type when we create variables with a numeric value.

   #### Long

   - The long data type can store whole numbers from -9223372036854775808 to 9223372036854775807. This is used when int is not large enough to store the value. Note that you should end the value with an "L":
   
     

  