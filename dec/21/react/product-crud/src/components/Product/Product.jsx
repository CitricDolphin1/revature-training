import {useState, useEffect} from 'react';
import { deleteProductById, getAllProducts, getProductById, updateProduct } from '../../services/ProductService';
import './Product.css';

function Product() {
    
    // Declaring an array of items to store product objects
    // const items = [
    //     {id: 1, pName: "Laptop", price: 800},
    //     {id: 2, pName: "Phone", price: 700},
    //     {id: 3, pName: "Headphones", price: 500},
    //     {id: 4, pName: "Sandwich", price: 10}
    // ];

    const [products, setProducts] = useState([]);
    const [product, setProduct] = useState({
        id: '',
        pName: '',
        price: ''
    })

    const loadProducts = async () => {
        try {
            const data = await getAllProducts();
            console.log(data);
            setProducts(data || []);
        } catch (error) {
            console.log(`Error fetching products: ${error}`);
        }
    }

    // Used when you want to execute a function automatically after the component renders (such as fetching data from api)
    useEffect(() => {
        loadProducts();
    }, []);
    // useEffect(() => {}) One arg: After every render
    // useEffect(() => {}, []) Empty array: After initial render
    // useEffect(() => {}, [id]) One specific ID: After initial render and whenever id changes

    const handleEdit = async (id) => {
        // alert(`Edit product ID: ${id}`);
        try {
            const data = await getProductById(id);
            setProduct(data);
        } catch (error) {
            console.log(`Error in handleEdit: ${error}`);
        }
    }

    const handleUpdate = async (data) => {
        if (!product.id) {
            alert('Please select the product to be edited.');
            return;
        }

        await updateProduct(product.id, product);
        alert('Product updated successfully');

        setProduct({
            id: '',
            pName: '',
            price: ''
        })

        loadProducts();
    }

    const handleDelete = async (id) => {
        // Keep only items where the id doesn't match the provided id
        // const deleteProducts = products.filter((p) => p.id !== id);
        console.log('Deleting specified product id ', id);
        await deleteProductById(id);
        alert('Product deleted successfully');
        loadProducts();
        // setProducts will reset the values of products and will reflect the changes automatically in the react component (using state)
        // setProducts(deleteProducts);
        // console.log(deleteProducts);
    }
    
    return (
        <div>
            <h2>Product List</h2>

            <div>
                <h3>Edit Product</h3>

                <input
                    type="text"
                    placeholder="Product Name"
                    value={product.pName}
                    onChange={(e) =>
                        setProduct({
                            ...product,
                            pName: e.target.value
                        })
                    }
                />

                <input
                    type="number"
                    placeholder="Price"
                    value={product.price}
                    onChange={(e) =>
                        setProduct({
                            ...product,
                            price: e.target.value
                        })
                    }
                />

                <button onClick={handleUpdate}>
                    Update Product
                </button>
            </div>

            <table border="1" cellPadding="10">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Price</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    {products.map((p) => {
                        return (
                            <tr key={p.id}>
                                <td>{p.id}</td>
                                <td>{p.pName}</td>
                                <td>{p.price}</td>
                                <td>
                                    <button onClick={() => handleEdit(p.id)}>Edit</button>
                                    <button onClick={() => handleDelete(p.id)}>Delete</button>
                                </td>
                            </tr>
                        );
                    })}
                </tbody>
            </table>

            

        </div>
    );
}

export default Product;