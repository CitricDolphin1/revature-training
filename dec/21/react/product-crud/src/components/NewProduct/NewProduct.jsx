import {useState} from 'react';
import {createProduct, getProductById} from '../../services/ProductService';

function NewProduct() {
    
    const [newProduct, setNewProduct] = useState(
        {
            id: '',
            pName: '',
            price: ''
        }
    )

    const handleCreation = async () => {
        console.log(newProduct.id);
        try {
            await getProductById(newProduct.id);
            alert('Product ID already exists.');
            return;
        } catch {}

        await createProduct(newProduct);
        setNewProduct({
            id: '',
            pName: '',
            price: ''
        })
        alert('Product created successfully!');
    }
    
    return (
        <div>
            <h2>New Product</h2>

            <input
                    type="number"
                    placeholder="Product ID"
                    value={newProduct.id}
                    onChange={(e) =>
                        setNewProduct({
                            ...newProduct,
                            id: e.target.value
                        })
                    }
                />

            <input
                    type="text"
                    placeholder="Product Name"
                    value={newProduct.pName}
                    onChange={(e) =>
                        setNewProduct({
                            ...newProduct,
                            pName: e.target.value
                        })
                    }
                />

            <input
                    type="number"
                    placeholder="Product Price"
                    value={newProduct.price}
                    onChange={(e) =>
                        setNewProduct({
                            ...newProduct,
                            price: e.target.value
                        })
                    }
                />

            <button onClick={handleCreation}>Create</button>
        </div>
    );
}

export default NewProduct;