import axios from 'axios';

const API_URL = 'http://localhost:3001';

export const getAllProducts = async () => {
    let response = await axios.get(`${API_URL}/products`);
    return await response.data;
}

export const getProductById = async (id) => {
    // e.g. http://localhost:3001/products/2
    let response = await axios.get(`${API_URL}/products/${id}`);
    return await response.data;
}

export const deleteProductById = async (id) => {
    console.log('Delete called');
    await axios.delete(`${API_URL}/products/${id}`);
}

export const updateProduct = async (id, updatedProduct) => {
    console.log(`Updating product ID ${id}, Product: ${JSON.stringify(updateProduct)}`);
    return axios.put(`${API_URL}/products/${id}`, updatedProduct);
}

export const createProduct = async (product) => {
    console.log("Creating Product: " + JSON.stringify(product));
    return await axios.post(`${API_URL}/products`, product);
};