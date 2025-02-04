<script>
  import { onMount } from 'svelte';
  let products = [];

  // ✅ Fetch data from the REST API
  onMount(async () => {
    try{
    const response = await fetch('http://localhost:8080/saas/catalog',{
      method: 'GET',
      headers: {
        'Content-Type': 'application/json',
        'X-API-KEY': 'fd0000719',        }

  });
      if (!response.ok) {
        throw new Error('Unauthorized access');
      }

      products = await response.json();
    } catch (error) {
      console.error('Error:', error);
    }
  });
</script>

<style>
  .abc{
   overflow-y:hidden;
    display: flex;
  }
  .product-card {
    border: 1px solid #ccc;
    padding: 16px;
    margin: 8px;
    border-radius: 8px;
    background-color: #f9f9f9;
  }
  h2,p{
    color:black;
  }
</style>

<h1>Product Catalog</h1>

{#if products.length > 0}
  <div class="abc">
    {#each products as product}
      <div class="product-card">
        <h2>{product.name}</h2>
        <p>Price: <br> ${product.price}</p>
        <p>size: <br> {product.size}</p>
        <p>color: <br> {product.color}</p>
<!--        <p>Price: <br> {stockMap[product.id}}</p>-->
      </div>
    {/each}
  </div>
{:else}
  <p>Loading products...</p>
{/if}
