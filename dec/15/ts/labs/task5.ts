interface vehicle {
    id? : number,
    brand? : string,
    model? : string
}

type requiredVehicle = Required<vehicle>;
type roVehicle = Readonly<vehicle>;

let myVehicle : vehicle = {
    id: 0,
    brand: "Lexus",
    model: "ES 350"
}

myVehicle.id = 3;