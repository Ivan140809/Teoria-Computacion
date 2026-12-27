console.log("hola mundo");

users.forEach(user => console.log(user));

const titulo = posts.map(post => post.title);
console.log(titulo);

const postUsuario1 = posts.filter(post=>post.userId === 1);
console.log(postUsuario1);

const tituloU1 = posts.filter(post=>post.userId===1).map(post=>post.title);
console.log(tituloU1);


const promLat = users.map(user => parseFloat(user.address.geo.lat))
                     .reduce((acc,lat)=>acc+lat, 0)/users.length;
console.log(promLat);

const functionlatlong =(lng1,lat1,lng2,lat2) => 
    Math.sqrt(Math.pow((lng2-lng1),2)+Math.pow((lat2-lat1),2));

const dist = (longitud,latitud,usu) => 
    usu.some(user => functionlatlong(longitud,latitud,parseFloat(user.address.geo.lng),parseFloat(user.address.geo.lat))<30);

console.log(dist(0, 0, users));
console.log(dist(81, -37, users));



