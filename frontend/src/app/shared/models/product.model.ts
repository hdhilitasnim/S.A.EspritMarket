export interface Product {
  id?: number;
  name: string;
  description: string;
  price: number;
  stock: number;
  active: boolean;
  createdAt?: string;
  storeId?: number;
  categoryId?: number;
  storeName?: string;
  categoryName?: string;
}