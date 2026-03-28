import os

files_to_delete = [
    r"c:\Users\Desktop\Desktop\FRAMEWORKMVC\Escuela-Patinaje-gr2\v1\src\main\java\com\escuela1\v1\controller\UserController.java",
    r"c:\Users\Desktop\Desktop\FRAMEWORKMVC\Escuela-Patinaje-gr2\v1\src\main\java\com\escuela1\v1\controller\EstudianteController.java",
    r"c:\Users\Desktop\Desktop\FRAMEWORKMVC\Escuela-Patinaje-gr2\v1\src\main\java\com\escuela1\v1\controller\index.java",
    r"c:\Users\Desktop\Desktop\FRAMEWORKMVC\Escuela-Patinaje-gr2\v1\src\main\java\com\escuela1\v1\model\UserModel.java",
    r"c:\Users\Desktop\Desktop\FRAMEWORKMVC\Escuela-Patinaje-gr2\v1\src\main\java\com\escuela1\v1\model\EstudianteModel.java",
    r"c:\Users\Desktop\Desktop\FRAMEWORKMVC\Escuela-Patinaje-gr2\v1\src\main\java\com\escuela1\v1\model\InstructorModel.java"
]

for file in files_to_delete:
    try:
        if os.path.exists(file):
            os.remove(file)
            print("Deleted:", file)
        else:
            print("Not found:", file)
    except Exception as e:
        print("Error deleting", file, ":", e)
