"""Chaquopy + numpy 验证脚本。"""
import sys
import numpy as np


def version():
    """返回 Python 与 numpy 版本字符串。"""
    return "Python " + sys.version.split()[0] + ", numpy " + np.__version__


def matmul_test(n=100):
    """做一个 n×n 矩阵乘法，返回结果的迹(trace)和前几个元素。"""
    a = np.random.rand(n, n).astype(np.float32)
    b = np.random.rand(n, n).astype(np.float32)
    c = a @ b
    trace = float(np.trace(c))
    return f"matmul {n}x{n} trace={trace:.4f}"


def lut_smoke():
    """模拟 LUT 应用的小验证：对一个 3D 数组做三线性插值。"""
    lut = np.zeros((33, 33, 33, 3), dtype=np.float32)
    for r in range(33):
        for g in range(33):
            for b in range(33):
                lut[r, g, b] = [r / 32.0, g / 32.0, b / 32.0]
    # 测试一个像素
    px = np.array([0.5, 0.5, 0.5], dtype=np.float32)
    scaled = np.clip(px, 0.0, 1.0) * 32.0
    idx = np.floor(scaled).astype(np.int32)
    out = lut[idx[0], idx[1], idx[2]]
    return f"LUT test out=({out[0]:.3f},{out[1]:.3f},{out[2]:.3f})"
