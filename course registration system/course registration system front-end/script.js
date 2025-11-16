function showcourses()
{
    fetch("http://localhost:8080/courses") //api end point
    .then((response) =>response.json())
    .then((courses) => {
        const  datatable = document.getElementById("coursetable")

        courses.forEach(course => {
            var row =` <tr>
                <td>${course.courseid}</td>
                <td>${course.coursename}</td>
                <td>${course.mentorname}</td>
                <td>${course.duration}</td>
            </tr>`
            datatable.innerHTML+=row;
        });
    })
};

function showstudents()
{
     fetch("http://localhost:8080/courses/enrolled") //api end point
    .then((response) =>response.json())
    .then((students) => {
        const  studenttable = document.getElementById("studenttable")

        students.forEach(student => {
            var row =` <tr>
                <td>${student.name}</td>
                <td>${student.emailid}</td>
                <td>${student.coursename}</td>
            </tr>`
            studenttable.innerHTML+=row;
        });
    })
};