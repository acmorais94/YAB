import { Injectable, OnModuleInit } from '@nestjs/common';
import { InjectModel } from '@nestjs/mongoose';
import { Model } from 'mongoose';
import { faker } from '@faker-js/faker';
import { Product, ProductDocument } from './schemas/product.schema';

@Injectable()
export class ProductsService implements OnModuleInit {
  constructor(
    @InjectModel(Product.name) private productModel: Model<ProductDocument>,
  ) {}

  async onModuleInit() {
    const count = await this.productModel.countDocuments().exec();
    if (count === 0) {
      await this.seedProducts(1000);
    }
  }

  private async seedProducts(count: number) {
    const now = new Date();
    const localISO = now.toLocaleString('sv-SE', { timeZone: 'America/Sao_Paulo', year: 'numeric', month: '2-digit', day: '2-digit', hour: '2-digit', minute: '2-digit', second: '2-digit', fractionalSecondDigits: 3 }).replace(' ', 'T') + '-03:00';
    const products = Array.from({ length: count }, (_, i) => ({
      id: i + 1,
      enabled: faker.datatype.boolean(),
      code: (i + 1).toString().padStart(6, '0'),
      description: faker.commerce.productDescription().toUpperCase().substring(0, 120),
      shortDescription: faker.commerce.productDescription().toUpperCase().substring(0, 60),
      reference: faker.string.alphanumeric(8).toUpperCase().substring(0, 12),
      mainProductCode: faker.string.alphanumeric(6).toUpperCase(),
      barCode: faker.string.numeric(12),
      factoryCode: faker.string.alphanumeric(5).toUpperCase().substring(0, 12),
      brandCode: faker.company.name().substring(0, 10).toUpperCase(),
      packaging: faker.commerce.productMaterial().toUpperCase().substring(0, 2),
      packagingQuantity: faker.number.int({ min: 1, max: 100 }),
      createdAt: localISO,
      updatedAt: localISO,
    }));
    await this.productModel.insertMany(products);
  }

  async findAll(): Promise<Product[]> {
    return this.productModel.find().exec();
  }

  async findOne(id: number): Promise<Product | null> {
    return this.productModel.findOne({ id }).exec();
  }
}