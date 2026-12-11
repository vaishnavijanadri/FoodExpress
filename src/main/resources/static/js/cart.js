
function addToCart(name, price) {
    let cart = JSON.parse(localStorage.getItem("cart")) || [];

    let existingItem = cart.find(item => item.name === name);

    if (existingItem) {
        existingItem.quantity++;
    } else {
        cart.push({
            name: name,
            price: price,
            quantity: 1
        });
    }

    localStorage.setItem("cart", JSON.stringify(cart));

    let totalItems = cart.reduce(
        (total, item) => total + item.quantity, 0
    );

    alert(name + " added to cart!");

    console.log("Total items in cart: " + totalItems);
}
