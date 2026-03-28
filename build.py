import subprocess

try:
    result = subprocess.run(["cmd.exe", "/c", "mvnw.cmd", "clean", "package", "-DskipTests"], capture_output=True, text=True, cwd="c:/Users/Desktop/Desktop/FRAMEWORKMVC/Escuela-Patinaje-gr2/v1")
    with open("c:/Users/Desktop/Desktop/FRAMEWORKMVC/Escuela-Patinaje-gr2/v1/build_result.txt", "w", encoding="utf-8") as f:
        f.write(result.stdout)
        f.write("\n---ERR---\n")
        f.write(result.stderr)
except Exception as e:
    with open("c:/Users/Desktop/Desktop/FRAMEWORKMVC/Escuela-Patinaje-gr2/v1/build_result.txt", "w", encoding="utf-8") as f:
        f.write(str(e))
