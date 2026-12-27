const procesar = (nombre, edad) =>
    universityData
        .filter(universidad => universidad.university_name === nombre)
        .flatMap(universidad => universidad.schools)
        .flatMap(facultad =>
            facultad.professors
                .filter(profesor => profesor.age > edad)
                .map(profesor => ({
                    nombre: profesor.name,
                    facultad: facultad.school_name,
                    edad: profesor.age
                }))
        );


console.log(procesar("Global Tech University", 18));


const procesarprom = (nombre, facultado) => {
    const edades = universityData
        .filter(universidad => universidad.university_name === nombre)
        .flatMap(universidad => universidad.schools)
        .filter(facultad => facultad.school_name === facultado)
        .flatMap(facultad => facultad.professors)
        .map(profesor => profesor.age);

    return edades.length === 0
        ? 0
        : edades.reduce((suma, edad) => suma + edad, 0) / edades.length;
};

console.log(procesarprom("Global Tech University", "School of Computer Science"));


const procesarcargo = (nombre, facultado, cargo) =>
    universityData
        .filter(universidad => universidad.university_name === nombre)
        .flatMap(universidad => universidad.schools)
        .filter(facultad => facultad.school_name === facultado)
        .flatMap(facultad => facultad.professors)
        .some(profesor => profesor.position === cargo);

console.log(procesarcargo("Global Tech University", "School of Computer Science", "Full Professor"));
console.log(procesarcargo("Pacific Arts University", "School of Music", "Full Professor"));
