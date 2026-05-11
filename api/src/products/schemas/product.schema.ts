import { Prop, Schema, SchemaFactory } from '@nestjs/mongoose';
import { Document } from 'mongoose';

export type ProductDocument = Product & Document;

@Schema()
export class Product {
  @Prop({ required: true })
  id: number;

  @Prop({ required: true })
  enabled: boolean;

  @Prop({ required: true })
  code: string;

  @Prop({ required: true })
  description: string;

  @Prop({ required: true })
  shortDescription: string;

  @Prop({ required: true })
  reference: string;

  @Prop({ required: true })
  mainProductCode: string;

  @Prop({ required: true })
  barCode: string;

  @Prop({ required: true })
  factoryCode: string;

  @Prop({ required: true })
  brandCode: string;

  @Prop({ required: true })
  packaging: string;

  @Prop({ required: true })
  packagingQuantity: number;

  @Prop({ required: true })
  createdAt: string;

  @Prop({ required: true })
  updatedAt: string;
}

export const ProductSchema = SchemaFactory.createForClass(Product);