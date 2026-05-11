import { OnModuleInit } from '@nestjs/common';
import { Model } from 'mongoose';
import { Product, ProductDocument } from './schemas/product.schema';
export declare class ProductsService implements OnModuleInit {
    private productModel;
    constructor(productModel: Model<ProductDocument>);
    onModuleInit(): Promise<void>;
    private seedProducts;
    findAll(): Promise<Product[]>;
    findOne(id: number): Promise<Product | null>;
}
