console.log("FUNCTIONS");

function getExperienceLevelF(experience) {
    if(experience < 1) {
        return "Beginner"
    } else if (experience >= 1 && experience < 3) {
        return "Intermediate";
    } else if (experience >= 3 && experience < 5) {
        return "Experienced";
    } else {
        return "Expert";
    }
}

console.log(getExperienceLevelF(0));
console.log(getExperienceLevelF(2));
console.log(getExperienceLevelF(3));
console.log(getExperienceLevelF(5));

function getExperienceSwitch(experience) {
    switch (true) {
        case (experience < 1):
            return "Beginner"
        case (experience < 3):
            return "Intermediate"
        case (experience < 5):
            return "Experienced"
        default:
            return "Expert"
    }
}

console.log(getExperienceSwitch(0));
console.log(getExperienceSwitch(2));
console.log(getExperienceSwitch(3));
console.log(getExperienceSwitch(5));

for (let i = 0; i < 5; i++) {
    console.log(i);
}

let j = 0;
while(j < 5) {
    console.log(j);
    j++;
}

