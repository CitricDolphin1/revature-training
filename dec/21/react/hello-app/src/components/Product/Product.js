import './Product.css';

const items = [
    {pCode: 1, pName: "Eggs"},
    {pCode: 2, pName: "Laptop"},
    {pCode: 3, pName: "Sandwich"},
];

const Product = () => {
    return (
        <div className="product" data-testid="Product">
            <h2 className="product-title">Product List</h2>
            <ul className="product-list">
                {/* Iterate through each object of array and apply conditional formatting + display as list item of unordered list */}
                {items.map((item) => (
                    // Iterating list item, uniquely identified by key item.pCode
                    <li key={item.pCode} className={
                        // Conditional formatting by choosing which class to apply
                            item.pName.toUpperCase().startsWith('S')
                                ? 'product-item highlight'
                                : 'product-item'
                        }>{item.pName}</li>
                ))}
            </ul>
        </div>
    );
}

export default Product;